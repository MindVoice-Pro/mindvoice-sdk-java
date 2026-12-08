#!/usr/bin/env python3
"""Генерирует Java-клиент публичного API из опубликованного OpenAPI."""

import argparse
import html
import json
import re
import sys
from pathlib import Path
from urllib.request import urlopen

import yaml

ROOT = Path(__file__).resolve().parents[1]
CONTRACT_URL = "https://developer.mindvoice.pro/openapi.yaml"
JAVA = ROOT / "src/main/java/pro/mindvoice/sdk"
GENERATED = "// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.\n"
HTTP_METHODS = {"get", "post", "patch", "delete", "put", "head", "options", "trace"}
JAVA_RESERVED = set("""
abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally
float for goto if implements import instanceof int interface long native new package private protected public return short
static strictfp super switch synchronized this throw throws transient try void volatile while true false null
clone finalize getClass hashCode notify notifyAll toString wait
""".split())
JAVA_TYPES = {
    "BigDecimal": "java.math.BigDecimal",
    "JsonNode": "com.fasterxml.jackson.databind.JsonNode",
    "List": "java.util.List",
    "Map": "java.util.Map",
}

# Сохраняем сигнатуры конструкторов, опубликованные до добавления этих полей.
PREVIOUS_CONSTRUCTOR_FIELDS = {
    "AnalysisQuestion": {"enabled"},
    "AnalysisQuestionInput": {"enabled"},
    "RecordingImport": {"description"},
    "RecordingItem": {"description"},
    "TranscriptionRunItem": {"result_reason"},
    "TranscriptionScenarioItem": {"trim_non_speech", "vad_settings"},
    "WorkspaceItem": {"avatar_url"},
}


def quoted(value):
    """Экранирует значение строкового литерала Java."""
    return json.dumps(value, ensure_ascii=False)


def java_name(name):
    """Преобразует имя HTTP-поля в допустимое имя поля Java."""
    parts = re.split(r"[_-]+", name)
    first = parts[0][:1].lower() + parts[0][1:]
    result = first + "".join(part[:1].upper() + part[1:] for part in parts[1:])
    if result in JAVA_RESERVED:
        result += "Value"
    if not re.fullmatch(r"[a-zA-Z][a-zA-Z0-9]*", result):
        raise ValueError(f"Недопустимое имя поля Java: {name}")
    return result


def javadoc(value):
    """Убирает разметку, которая могла бы сломать комментарий Java."""
    return html.escape(" ".join(str(value).split()), quote=False).replace("*/", "*&#47;").replace("@", "&#64;")


def imports(types):
    """Возвращает импорты стандартных и JSON-типов, использованных в объявлениях."""
    tokens = set(re.findall(r"[A-Za-z][A-Za-z0-9]*", " ".join(types)))
    return {JAVA_TYPES[token] for token in tokens & JAVA_TYPES.keys()}


def source(package, used_imports, contents):
    """Формирует исходник с единым заголовком и стабильным порядком импортов."""
    groups = [sorted(name for name in used_imports if name.startswith(prefix))
              for prefix in ("static ", "java.", "com.", "pro.")]
    import_text = "\n".join("".join(f"import {name};\n" for name in group) for group in groups if group)
    if import_text:
        import_text += "\n"
    return f"{GENERATED}package {package};\n\n{import_text}{contents}\n"


class Generator:
    """Строит реализации операций и граф используемых схем."""

    def __init__(self, spec, operation_names):
        """Запоминает спецификацию и публичные имена операций."""
        self.spec = spec
        self.operation_names = dict(operation_names)
        self.models = {}
        self.input_refs = set()
        self.files = {}

    def reference(self, schema):
        """Разрешает ссылку на локальную компоненту OpenAPI."""
        match = re.fullmatch(r"#/components/([^/]+)/([^/]+)", schema["$ref"])
        if not match:
            raise ValueError(f"Не поддерживается ссылка {schema['$ref']}")
        group, name = match.groups()
        return name, self.spec["components"][group][name]

    def mark_input(self, schema):
        """Отмечает схемы входных данных для генерации коротких конструкторов."""
        if "$ref" in schema:
            name, target = self.reference(schema)
            if name not in self.input_refs:
                self.input_refs.add(name)
                self.mark_input(target)
            return
        for nested in schema.get("properties", {}).values():
            self.mark_input(nested)
        for field in ("items", "additionalProperties"):
            if isinstance(schema.get(field), dict):
                self.mark_input(schema[field])
        for variant in schema.get("anyOf", []) + schema.get("oneOf", []):
            self.mark_input(variant)

    def java_type(self, schema):
        """Выбирает Java-тип схемы и регистрирует именованные модели."""
        if "$ref" in schema:
            name, target = self.reference(schema)
            if name == "JsonValue":
                return "JsonNode"
            if "properties" in target:
                if not re.fullmatch(r"[A-Z][A-Za-z0-9]*", name):
                    raise ValueError(f"Недопустимое имя модели Java: {name}")
                self.models[name] = target
                return name
            return self.java_type(target)

        # Union календарной границы сводится к строке, nullable — к ссылочному типу Java.
        variants = schema.get("anyOf", schema.get("oneOf"))
        if variants is not None:
            types = {self.java_type(item) for item in variants if item.get("type") != "null"}
            return types.pop() if len(types) == 1 else "JsonNode"

        schema_type = schema.get("type", schema.get("format"))
        if schema_type == "array":
            return f"List<{self.java_type(schema['items'])}>"
        if schema_type == "object" and isinstance(schema.get("additionalProperties"), dict):
            return f"Map<String, {self.java_type(schema['additionalProperties'])}>"
        if schema_type == "integer":
            if schema.get("format") == "int32" or schema.get("maximum") == 2147483647:
                return "Integer"
            return "Long"
        scalar = {"number": "BigDecimal", "boolean": "Boolean", "string": "String", "date": "String", "date-time": "String"}
        if schema_type not in scalar:
            raise ValueError(f"Не поддерживается схема {schema}")
        return scalar[schema_type]

    def model(self, name, schema):
        """Формирует record с исходными JSON-именами и типами полей."""
        required = set(schema.get("required", []))
        fields = sorted(schema["properties"].items(), key=lambda field: field[0] not in required)
        components = [(wire, java_name(wire), self.java_type(value), value) for wire, value in fields]
        if len({name for _, name, _, _ in components}) != len(components):
            raise ValueError(f"Совпадение имён полей модели {name}")

        description = schema.get("description") or f"Модель {name} публичного API."
        lines = ["/**", f" * {javadoc(description)}", " *"]
        for wire, field, _, value in components:
            meaning = value.get("description") or f"поле {wire}"
            allowed = value.get("enum", [])
            if allowed:
                meaning += " Значения: " + ", ".join(map(str, allowed)) + "."
            lines.append(f" * @param {field} {javadoc(meaning)}")
        lines.extend([" */", f"public record {name}("])

        # Сохраняем имена snake_case, даже если в Java свойство переименовано.
        properties = [f"        @JsonProperty({quoted(wire)}) {kind} {field}" for wire, field, kind, _ in components]
        lines.append(",\n".join(properties))

        # Короткий конструктор запроса и прежняя полная сигнатура используют канонический конструктор.
        fields = set(schema["properties"])
        constructors = []
        added_fields = PREVIOUS_CONSTRUCTOR_FIELDS.get(name, set())
        if added_fields and added_fields <= fields and not added_fields & required:
            constructors.append((fields - added_fields, "Создаёт модель без добавленных необязательных полей."))
        if name in self.input_refs and required < fields and (not constructors or constructors[0][0] != required):
            constructors.append((required, "Создаёт запрос без необязательных полей."))

        if constructors:
            lines.append(") {")
            for included, comment in constructors:
                arguments = ", ".join(f"{kind} {field}" for wire, field, kind, _ in components if wire in included)
                forwarded = ", ".join(field if wire in included else "null" for wire, field, _, _ in components)
                lines.extend([f"    /** {comment} */", f"    public {name}({arguments}) {{",
                              f"        this({forwarded});", "    }", ""])
            lines[-1] = "}"
        else:
            lines.append(") {}")
        used_imports = {"com.fasterxml.jackson.annotation.JsonProperty"} | imports(kind for _, _, kind, _ in components)
        return source("pro.mindvoice.sdk.model", used_imports, "\n".join(lines))

    def parameters(self, class_name, parameters):
        """Формирует именованные настройки query-параметров и заголовков операции."""
        method = java_name(class_name.removesuffix("Params"))
        lines = [f"/** Необязательные параметры метода {{@code {method}}}. */",
                 f"public final class {class_name} {{",
                 "    private final RequestParameters values = new RequestParameters();", "",
                 "    /** Создаёт пустой набор параметров операции. */", f"    public {class_name}() {{}}"]
        used_imports = set()
        names = set()
        for parameter in parameters:
            wire = parameter["name"]
            field = java_name(wire)
            if field in names:
                raise ValueError(f"Совпадение имён параметров {class_name}: {field}")
            names.add(field)
            kind, strategy = self.parameter_type(parameter)
            used_imports.update(imports([kind]))
            self.add_model_imports(used_imports, kind)
            meaning = parameter.get("description") or parameter.get("schema", {}).get("description")
            meaning = meaning or f"Задаёт параметр {wire}."
            allowed = parameter.get("schema", {}).get("enum", [])
            if allowed:
                meaning += " Значения: " + ", ".join(map(str, allowed)) + "."
            lines.extend(["", f"    /** {javadoc(meaning)} Значение null убирает параметр из запроса. */",
                          f"    public {class_name} {field}({kind} value) {{",
                          f"        values.{strategy}({quoted(wire)}, value);", "        return this;", "    }"])
        lines.extend(["", "    /** Возвращает параметры для формирования HTTP-запроса. */",
                      "    RequestParameters values() {", "        return values;", "    }", "}"])
        return source("pro.mindvoice.sdk", used_imports, "\n".join(lines))

    def parameter_type(self, parameter):
        """Выбирает тип параметра и способ его HTTP-сериализации."""
        place = parameter["in"]
        if "content" in parameter:
            if place != "query" or set(parameter["content"]) != {"application/json"}:
                raise ValueError(f"Не поддерживается содержимое параметра {parameter['name']}")
            schema = parameter["content"]["application/json"]["schema"]
            self.mark_input(schema)
            return self.java_type(schema), "json"

        kind = self.java_type(parameter["schema"])
        if place == "header" and kind == "String" and parameter.get("style", "simple") == "simple":
            return kind, "header"
        if place == "query" and parameter.get("style", "form") == "form" and parameter.get("explode", True):
            return kind, "query"
        raise ValueError(f"Не поддерживается параметр {parameter['name']}")

    def add_model_imports(self, pending_imports, kind):
        """Добавляет импорты моделей из имени и параметров обобщённого типа."""
        for token in re.findall(r"[A-Za-z][A-Za-z0-9]*", kind):
            if token in self.models:
                pending_imports.add(f"pro.mindvoice.sdk.model.{token}")

    def response_type(self, operation):
        """Различает типизированные JSON-ответы и потоковые файловые ответы."""
        kinds = set()
        for code, response in operation["responses"].items():
            if not code.startswith("2"):
                continue
            content = response["content"]
            if set(content) == {"application/json"}:
                kinds.add(self.java_type(content["application/json"]["schema"]))
            elif content and all(value["schema"].get("format") == "binary" for value in content.values()):
                kinds.add("FileResponse")
            else:
                raise ValueError(f"Не поддерживается успешный ответ {operation['operationId']}: {code}")
        if len(kinds) != 1:
            raise ValueError(f"Разные схемы успешных ответов {operation['operationId']}: {kinds}")
        kind = kinds.pop()
        if kind != "FileResponse" and kind not in self.models:
            raise ValueError(f"Успешный ответ {operation['operationId']} должен ссылаться на JSON-модель.")
        return kind

    def operation(self, method, path, operation, name, summary, used_imports):
        """Формирует типизированный метод и проверяет форму его HTTP-контракта."""
        description = javadoc(summary or operation.get("description") or operation["summary"])
        parameters = [self.reference(p)[1] if "$ref" in p else p for p in operation.get("parameters", [])]
        path_parameters = {p["name"]: p for p in parameters if p["in"] == "path"}
        other = [p for p in parameters if p["in"] != "path"]
        arguments = []
        route = []
        for part in path.split("/")[1:]:
            if match := re.fullmatch(r"{([^}]+)}", part):
                parameter = path_parameters.pop(match[1])
                kind = self.java_type(parameter["schema"])
                field = java_name(match[1])
                if parameter.get("style", "simple") != "simple" or kind not in {"String", "Integer"}:
                    raise ValueError(f"Не поддерживается сегмент пути {match[1]}")
                arguments.append((kind if kind == "String" else "int", field))
                value = field if kind == "String" else f"Integer.toString({field})"
                route.append(f"segment({value})")
            else:
                if not re.fullmatch(r"[a-zA-Z0-9_-]+", part):
                    raise ValueError(f"Не поддерживается статический сегмент пути {part}")
                route.append(quoted(part))
        if path_parameters:
            raise ValueError(f"Параметры отсутствуют в пути {path}: {path_parameters.keys()}")

        # Путь собирается из уже экранированных динамических сегментов.
        route_code = f'String.join("/", "", {", ".join(route)})'
        result = self.response_type(operation)
        self.add_model_imports(used_imports, result)
        request_body = operation.get("requestBody", {})
        content = request_body.get("content", {})
        if content and not request_body.get("required"):
            raise ValueError(f"Необязательное тело запроса требует явной обработки в {name}")
        if not content:
            input_type = None
        elif set(content) == {"application/json"}:
            schema = content["application/json"]["schema"]
            self.mark_input(schema)
            input_type = self.java_type(schema)
            self.add_model_imports(used_imports, input_type)
        elif set(content) == {"multipart/form-data"} and name == "uploadRecording":
            self.check_upload(method, result, content["multipart/form-data"]["schema"])
            input_type = "UploadRecordingInput"
        else:
            raise ValueError(f"Не поддерживается тело запроса {name}")

        if input_type:
            arguments.append((input_type, "input"))

        setup = []
        if name == "exportTranscript":
            self.check_export(other)
            arguments.append(("TranscriptFormat", "format"))
            setup = ["var parameters = new RequestParameters();",
                     'parameters.query("format", Objects.requireNonNull(format, "Укажите формат экспорта.").value());']
            request_params = "parameters"
        elif other:
            if any(p.get("required") for p in other):
                raise ValueError(f"Не поддерживаются обязательные параметры {name}")
            class_name = name[0].upper() + name[1:] + "Params"
            self.files[JAVA / f"{class_name}.java"] = self.parameters(class_name, other)
            arguments.append((class_name, "params"))
            request_params = "params == null ? null : params.values()"
        else:
            request_params = "null"

        if input_type:
            setup.insert(0, 'Objects.requireNonNull(input, "Укажите данные запроса.");')
        if result == "FileResponse":
            if method != "get" or input_type:
                raise ValueError(f"Не поддерживается файловая операция {name}")
            call = f"transport.file(path, {request_params})"
        elif input_type == "UploadRecordingInput":
            if other:
                raise ValueError("Настройки multipart-запроса требуют явной обработки.")
            call = "transport.upload(path, input)"
        else:
            input_param = "input" if input_type else "null"
            call = f"transport.json({quoted(method.upper())}, path, {request_params}, {input_param}, {result}.class)"

        lines = []
        file_note = " Закройте возвращённый файл после чтения." if result == "FileResponse" else ""
        if other and name != "exportTranscript":
            args = ", ".join(f"{kind} {field}" for kind, field in arguments[:-1])
            forwarded = ", ".join([field for _, field in arguments[:-1]] + ["null"])
            lines += [f"    /** {description}{file_note} Использует параметры сервера по умолчанию. */",
                      f"    public {result} {name}({args}) throws IOException, InterruptedException {{",
                      f"        return {name}({forwarded});", "    }", ""]

        args = ", ".join(f"{kind} {field}" for kind, field in arguments)
        lines += [f"    /** {description}{file_note} */",
                  f"    public {result} {name}({args}) throws IOException, InterruptedException {{",
                  f"        String path = {route_code};", *(f"        {line}" for line in setup),
                  f"        return {call};", "    }"]
        return "\n".join(lines)

    def check_upload(self, method, result, schema):
        """Сверяет поля, которые вручную сериализует потоковый multipart-транспорт."""
        form = self.reference(schema)[1]
        props = form["properties"]
        expected = {"file", "description", "metadata", "recorded_at", "retention_days", "check_duplicates"}
        if (method != "post" or result != "RecordingItemResponse" or set(props) != expected
                or set(form["required"]) != {"file"} or props["file"].get("format") != "binary"
                or self.java_type(props["description"]) != "String"
                or self.java_type(props["metadata"]) != "Map<String, JsonNode>"
                or self.reference(props["recorded_at"])[1].get("format") != "date-time"
                or self.java_type(props["retention_days"]) != "Integer"
                or self.java_type(props["check_duplicates"]) != "Boolean"):
            raise ValueError("Контракт потоковой загрузки изменился. Проверьте Transport.upload.")

    def check_export(self, parameters):
        """Сверяет перечисление форматов с контрактом exportTranscript."""
        if len(parameters) != 1:
            raise ValueError("Изменились параметры экспорта.")
        parameter = parameters[0]
        expected = {"srt", "vtt", "txt", "txt_timestamps"}
        if (parameter["name"] != "format" or parameter["in"] != "query" or not parameter.get("required")
                or set(parameter["schema"].get("enum", [])) != expected):
            raise ValueError("Изменился контракт форматов экспорта. Проверьте TranscriptFormat.")

    def generate(self):
        """Генерирует все операции и только достижимые из них модели."""
        methods = []
        names = set()
        used_imports = {"java.io.IOException", "java.net.URI", "java.util.Objects",
                        "static pro.mindvoice.sdk.Transport.segment"}
        for path, operations in self.spec["paths"].items():
            for method, operation in operations.items():
                if method not in HTTP_METHODS:
                    raise ValueError(f"Не поддерживается свойство объекта PathItem: {method}")
                identifier = operation["operationId"]
                naming = self.operation_names.pop(identifier, {})
                name = naming.get("name") or java_name(identifier)
                if java_name(name) != name or name in names:
                    raise ValueError(f"Недопустимое или повторное имя операции: {name}")
                names.add(name)
                methods.append(self.operation(method, path, operation, name, naming.get("summary"), used_imports))
        if self.operation_names:
            raise ValueError(f"Операции из сопоставления отсутствуют в OpenAPI: {sorted(self.operation_names)}")

        # Модель конверта нужна транспорту даже при отсутствии успешных ссылок на неё.
        self.java_type({"$ref": "#/components/schemas/ErrorResponse"})
        pending = list(self.models)
        while pending:
            for name in pending:
                self.files[JAVA / f"model/{name}.java"] = self.model(name, self.models[name])
            pending = [name for name in self.models if JAVA / f"model/{name}.java" not in self.files]

        header = """\
/** Типизированный клиент публичного API MindVoice с API-ключом Workspace. */
public final class Client {
    /** Адрес публичного API MindVoice. */
    public static final URI DEFAULT_BASE_URL = URI.create("https://api.mindvoice.pro");

    private final Transport transport;

    /** Создаёт клиент с настройками по умолчанию. */
    public Client(String apiKey) {
        this(builder(apiKey).transport());
    }

    /** Принимает транспорт с проверенной конфигурацией. */
    Client(Transport transport) {
        this.transport = transport;
    }

    /** Создаёт настройки клиента для API-ключа Workspace. */
    public static ClientBuilder builder(String apiKey) {
        return new ClientBuilder(apiKey);
    }
"""
        self.files[JAVA / "Client.java"] = source("pro.mindvoice.sdk", used_imports,
                                                 header + "\n" + "\n\n".join(methods) + "\n}")
        return self.files


def read_specification(local):
    """Читает OpenAPI с портала разработчиков или из явно указанного файла."""
    if local:
        return yaml.safe_load(local.read_bytes())
    with urlopen(CONTRACT_URL, timeout=30) as response:
        return yaml.safe_load(response.read())


def update_sources(files, check):
    """Обновляет только сгенерированные файлы и проверяет воспроизводимость."""
    existing = {file for file in JAVA.rglob("*.java") if file.read_text(encoding="utf-8").startswith(GENERATED)}
    stale = existing - files.keys()
    changed = {file for file, expected in files.items()
               if file not in existing or file.read_text(encoding="utf-8") != expected}
    if check:
        for file in sorted(stale | changed):
            print(f"Требуется обновить {file.relative_to(ROOT)}", file=sys.stderr)
        return int(bool(stale or changed))

    # Защищаем рукописные классы от совпадений с будущими именами OpenAPI.
    for file in changed:
        if file.exists() and file not in existing:
            raise ValueError(f"Сгенерированный класс совпал с рукописным файлом {file.relative_to(ROOT)}")
    for file in sorted(changed):
        file.parent.mkdir(parents=True, exist_ok=True)
        file.write_text(files[file], encoding="utf-8")
    for file in sorted(stale):
        file.unlink()
    return 0


def main():
    """Загружает контракт и обновляет исходники SDK."""
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--spec", type=Path, help="локальный YAML или JSON для проверки изменения контракта")
    parser.add_argument("--check", action="store_true", help="проверить исходники без изменения файлов")
    args = parser.parse_args()
    operation_names = yaml.safe_load((ROOT / "tools/operation-names.yaml").read_text(encoding="utf-8"))
    files = Generator(read_specification(args.spec), operation_names).generate()
    return update_sources(files, args.check)


if __name__ == "__main__":
    sys.exit(main())
