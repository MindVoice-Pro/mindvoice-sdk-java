# MindVoice SDK для Java

Клиент публичного API MindVoice для серверных Java-приложений. Поддерживает
43 операции с API-ключом Workspace, включая загрузку и импорт аудио,
запуски транскрибации и анализа, получение результатов и скачивание файлов.

[Портал разработчиков](https://developer.mindvoice.pro/) ·
[Справочник API](https://developer.mindvoice.pro/api-reference/)

## Установка из Maven Central

Требуется **Java 17 или новее**. Добавьте зависимость в секцию
`<dependencies>` файла `pom.xml` вашего приложения.

```xml
<dependency>
    <groupId>pro.mindvoice</groupId>
    <artifactId>mindvoice-sdk</artifactId>
    <version>0.1.2</version>
</dependency>
```

Запустите `mvn compile` из каталога приложения. Maven загрузит SDK и его
зависимости из Maven Central. [MindVoice SDK 0.1.2 в Maven Central](https://central.sonatype.com/artifact/pro.mindvoice/mindvoice-sdk/0.1.2)

Клиент и параметры операций находятся в пакете `pro.mindvoice.sdk`,
модели запросов и ответов — в `pro.mindvoice.sdk.model`.

## API-ключ и первый запрос

В MindVoice откройте **Настройки → Workspace → API-ключи** и создайте
ключ с нужными правами. Передайте его приложению через переменную
окружения `MINDVOICE_API_KEY`. Клиент сам формирует заголовок
`Authorization: Bearer …` и обращается к `https://api.mindvoice.pro`.
[Получение API-ключа](https://developer.mindvoice.pro/docs/getting-started/authentication/)

```java
import pro.mindvoice.sdk.Client;

public class Main {
    /** Выводит ID и названия пространств, доступных API-ключу. */
    public static void main(String[] args) throws Exception {
        String apiKey = System.getenv("MINDVOICE_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("Задайте MINDVOICE_API_KEY.");
        }

        var client = new Client(apiKey);
        for (var workspace : client.listWorkspaces().workspaces()) {
            System.out.println(workspace.id() + "\t" + workspace.name());
        }
    }
}
```

Переиспользуйте клиент для запросов с одним ключом. Через
`Client.builder(apiKey)` можно задать `baseUrl(URI)` для тестового окружения
или доверенного прокси и `requestTimeout(Duration)` для ожидания HTTP-ответа.
По умолчанию время подключения составляет 10 секунд, ожидания ответа —
60 секунд. Внедрённый `HttpClient` должен использовать
`HttpClient.Redirect.NEVER`. Таймаут запроса применяется по правилам
`HttpRequest.timeout`. Открытый поток файла закрывайте по завершении чтения.

| Действие | Право ключа |
| --- | --- |
| Загрузка аудио и импорт по ссылке | `recordings:write` |
| Проверка состояния и скачивание аудио | `recordings:read` |
| Ручной запуск транскрибации | `transcripts:write` |
| Чтение сценариев и запусков транскрибации, получение и экспорт текста расшифровки | `transcripts:read` |
| Ручной запуск анализа | `analysis:write` |
| Чтение сценариев и запусков анализа, получение результатов | `analysis:read` |

## Загрузка и импорт аудио

В примерах ниже `workspaceId` — ID, полученный из `listWorkspaces()`.
`UploadRecordingInput.fromPath` передаёт локальный файл потоком. Для
своего источника используйте `fromStream` с поставщиком, который открывает
новый поток при каждом обращении транспорта. Закрытием переданного потока
управляет HTTP-клиент.

```java
var upload = pro.mindvoice.sdk.UploadRecordingInput.fromPath(
        java.nio.file.Path.of("call.mp3"), "audio/mpeg");
String recordingId = client.uploadRecording(workspaceId, upload).recording().id();
```

Через конструктор `UploadRecordingInput` можно дополнительно передать
метаданные, время начала записи, срок хранения, флаг проверки дубликатов
и описание записи последним аргументом.
Ключи верхнего уровня метаданных должны соответствовать `[a-z0-9_]{1,64}`.

Для импорта передайте прямую ссылку на файл, доступную MindVoice.

```java
var source = new pro.mindvoice.sdk.model.RecordingImportFile(audioUrl);
var input = new pro.mindvoice.sdk.model.RecordingImport(
        source, "Звонок по заявке клиента", null, null, null, null);
var imported = client.importRecording(workspaceId, input);
String recordingId = imported.recording().id();
```

Описание принимает обычный текст или Markdown до 1 048 576 байт в UTF-8.
Сохранённое значение доступно через `recording().description()`.
Чтобы выбрать записи из сценариев хранилища, передайте в `listRecordings`
параметры `new ListRecordingsParams().source(java.util.List.of("Scenario"))`.

Проверяйте `getRecording(workspaceId, recordingId).recording().processing().status()`
с паузой между запросами. Статус `completed` означает, что аудио подготовлено.
При `failed`, `download_failed` или `duplicate` проверьте карточку записи
и состояние импорта. [От загрузки до результата](https://developer.mindvoice.pro/docs/guides/upload-and-results/)

## Транскрибация и анализ

Сценарии настраиваются в MindVoice. При включённом автоматическом сценарии
найдите запуск через `listTranscriptionRuns` или `listAnalysisRuns` с фильтром
`recordingId`. Для ручного запуска выберите ID из `listTranscriptionScenarios`
или `listAnalysisScenarios`. [Руководство по сценариям](https://developer.mindvoice.pro/docs/guides/scenarios/)

После подготовки аудио запустите транскрибацию и сохраните ID запуска.

```java
var input = new pro.mindvoice.sdk.model.TranscriptionRunCreate(transcriptionScenarioId);
String transcriptionRunId = client.startTranscriptionRun(workspaceId, recordingId, input).run().id();
```

Проверяйте статус через
`getTranscriptionRun(workspaceId, transcriptionRunId).run().execution().status()`.
При `completed` получите текст нужной версии через
`getTranscript(workspaceId, transcriptionRunId).transcript()`. При
`failed` или `cancelled` запрашивать текст этого запуска больше не нужно.
`transcript.content().segments()` содержит сегменты, `transcript.id()` —
идентификатор для запуска анализа по этой версии текста.

```java
var transcript = client.getTranscript(workspaceId, transcriptionRunId).transcript();
var input = new pro.mindvoice.sdk.model.AnalysisRunCreate(analysisScenarioId, transcript.id());
String analysisRunId = client.startAnalysisRun(workspaceId, recordingId, input).run().id();
```

Статус анализа доступен через `getAnalysisRun(workspaceId, analysisRunId)`.
После `completed` получите ответы на критерии и резюме.

```java
var result = client.getRecordingAnalysisResult(workspaceId, recordingId, analysisRunId).result().result();
System.out.println(result.answers());
System.out.println(result.summary());
```

[Получение результата анализа](https://developer.mindvoice.pro/docs/guides/upload-and-results/#4-получите-ai-анализ)

## Скачивание файлов

`downloadRecording` возвращает исходное аудио. Для диапазона передайте
`new DownloadRecordingParams().range("bytes=0-1048575")`. У частичного
ответа статус `206` и заголовок `Content-Range`.

`exportTranscript` поддерживает `SRT`, `VTT`, `TXT` и `TXT_TIMESTAMPS`.
Оба метода возвращают `FileResponse` с открытым потоком. Закройте ответ
через `try-with-resources`.

```java
try (var response = client.exportTranscript(
        workspaceId, transcriptionRunId, pro.mindvoice.sdk.TranscriptFormat.SRT)) {
    java.nio.file.Files.copy(response.body(), java.nio.file.Path.of("call.srt"));
}
```

[Форматы экспорта](https://developer.mindvoice.pro/docs/guides/upload-and-results/#скачивание-расшифровки)

## Списки и ошибки

Для методов списков используйте соответствующий класс параметров. При
переходе между страницами сохраняйте фильтры и сортировку. Увеличивайте
`offset` на число полученных записей и завершайте обход на пустой странице
или при достижении `pagination().totalCount()`, если API вернул это поле.
[Правила пагинации](https://developer.mindvoice.pro/docs/guides/pagination/)

```java
var params = new pro.mindvoice.sdk.ListRecordingsParams().pageSize(50).offset(0);
var page = client.listRecordings(workspaceId, params);
for (var recording : page.recordings()) {
    System.out.println(recording.id());
}
```

`ApiException` содержит `statusCode()`, `code()`, `violations()` и
`requestId()`. `retryAfter()` возвращает подсказку сервера для повторного
запроса, если она была получена. Сетевые ошибки обрабатывайте как
`IOException`, а прерывание запроса — как `InterruptedException`.

Повторами управляет приложение. После сетевой ошибки при загрузке или
запуске сначала проверьте состояние операции. В случае сбоя фоновой задачи
`retryTranscriptionRun` и `retryAnalysisRun` возвращают ID нового запуска.
[Обработка ошибок](https://developer.mindvoice.pro/docs/guides/error-handling/)

## Обновление SDK

Генератор загружает опубликованный OpenAPI. Стабильные имена Java-методов
и краткие описания хранятся в `tools/operation-names.yaml`. Сгенерированные
классы входят в репозиторий, поэтому для сборки JAR достаточно Java и Maven.
Для обновления исходников требуется Python 3.9 или новее.
[Опубликованная спецификация OpenAPI](https://developer.mindvoice.pro/openapi.yaml)

```bash
python3 -m venv .venv
.venv/bin/python -m pip install -r tools/requirements.txt
.venv/bin/python tools/generate.py
.venv/bin/python tools/generate.py --check
mvn clean verify
```

Для проверки новой версии контракта до публикации передайте
`--spec /path/to/openapi.yaml`. Генератор проверяет совместимость
потоковой загрузки и форматов экспорта с реализацией SDK. После генерации
проверьте изменения в методах и моделях.

## Публикация в Maven Central

GitHub Actions публикует `pro.mindvoice:mindvoice-sdk` при выходе стабильного
GitHub Release. Задача сверяет тег с версией в `pom.xml`, запускает тесты,
собирает JAR, исходники и Javadoc, подписывает их вместе с POM и ждёт
статуса `PUBLISHED` в Central Portal. SDK распространяется по [Apache License 2.0](LICENSE).

### Однократная настройка

1. Подтвердите namespace `pro.mindvoice` в Central Portal через DNS домена
   `mindvoice.pro`. От имени пользователя с доступом к namespace создайте
   токен публикации. [Регистрация namespace](https://central.sonatype.org/register/namespace/) ·
   [Токен публикации](https://central.sonatype.org/publish/generate-portal-token/)
2. Подготовьте защищённый паролем OpenPGP-ключ для подписи релизов и отправьте
   его публичную часть на поддерживаемый сервер ключей, например
   `keyserver.ubuntu.com`. Для секрета подписи нужен закрытый ключ в формате
   ASCII Armor, полученный через `gpg --armor --export-secret-keys <fingerprint>`.
   [Требования к ключам OpenPGP](https://central.sonatype.org/publish/requirements/gpg/)
3. В настройках GitHub-репозитория создайте окружение `maven-central`
   и добавьте в него секреты из таблицы. [Настройки окружений репозитория](https://github.com/MindVoice-Pro/mindvoice-sdk-java/settings/environments)

| Секрет | Значение |
| --- | --- |
| `MAVEN_CENTRAL_USERNAME` | Имя пользователя, выданное вместе с токеном Central Portal |
| `MAVEN_CENTRAL_PASSWORD` | Пароль токена Central Portal |
| `MAVEN_GPG_KEY` | Закрытый OpenPGP-ключ в формате ASCII Armor |
| `MAVEN_GPG_PASSPHRASE` | Пароль закрытого ключа |

### Выпуск версии

1. Установите релизную версию в `pom.xml`, например `0.1.0`, и включите
   изменение в коммит релиза.
2. Опубликуйте обычный GitHub Release с соответствующим тегом `v0.1.0` на этом
   коммите. Задача публикации запускается для стабильных версий формата `X.Y.Z`.
3. Проверьте результат задачи в GitHub Actions. Если она завершилась после
   загрузки пакета, проверьте статус в Central Portal перед повторным запуском.
   [Развёртывания Central Portal](https://central.sonatype.com/publishing/deployments)

Каждая опубликованная версия Maven Central неизменяема. Исправления выпускайте
следующей версией. [Правила версий Maven Central](https://central.sonatype.org/publish/requirements/immutability/)
