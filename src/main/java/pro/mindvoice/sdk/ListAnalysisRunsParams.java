// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

import java.util.List;

import pro.mindvoice.sdk.model.MetadataFilter;
import pro.mindvoice.sdk.model.MetadataGroup;

/** Необязательные параметры метода {@code listAnalysisRuns}. */
public final class ListAnalysisRunsParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public ListAnalysisRunsParams() {}

    /** Задаёт параметр is_test. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams isTest(Boolean value) {
        values.query("is_test", value);
        return this;
    }

    /** not_annulled — только неаннулированные (по умолчанию); annulled — только аннулированные; all — все результаты. Значения: not_annulled, annulled, all. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams annulmentStatus(String value) {
        values.query("annulment_status", value);
        return this;
    }

    /** Задаёт параметр recording_id. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams recordingId(String value) {
        values.query("recording_id", value);
        return this;
    }

    /** Задаёт параметр transcription_run_id. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams transcriptionRunId(String value) {
        values.query("transcription_run_id", value);
        return this;
    }

    /** Задаёт параметр execution_id. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams executionId(String value) {
        values.query("execution_id", value);
        return this;
    }

    /** Задаёт параметр id. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams id(String value) {
        values.query("id", value);
        return this;
    }

    /** Задаёт параметр file_id. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams fileId(String value) {
        values.query("file_id", value);
        return this;
    }

    /** Задаёт параметр transcription_id. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams transcriptionId(String value) {
        values.query("transcription_id", value);
        return this;
    }

    /** Задаёт параметр search. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams search(String value) {
        values.query("search", value);
        return this;
    }

    /** Задаёт параметр status. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams status(List<String> value) {
        values.query("status", value);
        return this;
    }

    /** Задаёт параметр scenario. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams scenario(List<String> value) {
        values.query("scenario", value);
        return this;
    }

    /** Задаёт параметр model. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams model(List<String> value) {
        values.query("model", value);
        return this;
    }

    /** Задаёт параметр transcription_scenario. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams transcriptionScenario(List<String> value) {
        values.query("transcription_scenario", value);
        return this;
    }

    /** Задаёт параметр has_summary. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams hasSummary(Boolean value) {
        values.query("has_summary", value);
        return this;
    }

    /** Минимальное количество отклонений включительно. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams flagsFrom(Long value) {
        values.query("flags_from", value);
        return this;
    }

    /** Максимальное количество отклонений включительно. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams flagsTo(Long value) {
        values.query("flags_to", value);
        return this;
    }

    /** Показывать исходные запуски, для которых создан повтор с retry_of_id. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams includeRetried(Boolean value) {
        values.query("include_retried", value);
        return this;
    }

    /** Задаёт параметр created_from. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams createdFrom(String value) {
        values.query("created_from", value);
        return this;
    }

    /** Задаёт параметр created_to. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams createdTo(String value) {
        values.query("created_to", value);
        return this;
    }

    /** Включительная нижняя граница даты и времени исходной записи. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams recordedFrom(String value) {
        values.query("recorded_from", value);
        return this;
    }

    /** Включительная верхняя граница даты и времени исходной записи. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams recordedTo(String value) {
        values.query("recorded_to", value);
        return this;
    }

    /** Задаёт параметр criterion_id. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams criterionId(String value) {
        values.query("criterion_id", value);
        return this;
    }

    /** Задаёт параметр question_op. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams questionOp(String value) {
        values.query("question_op", value);
        return this;
    }

    /** Задаёт параметр question_value. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams questionValue(String value) {
        values.query("question_value", value);
        return this;
    }

    /** JSON-массив условий {scenario_id, criterion_id, op, value?, values?}. Операторы yes/no — boolean, contains/filled/empty — текст, any — список. filled/empty не требуют value/values и проверяют существующий текстовый ответ применимого вопроса snapshot; отсутствие ответа или результата не считается пустотой. Между условиями И, между values ИЛИ. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams criterionFilters(String value) {
        values.query("criterion_filters", value);
        return this;
    }

    /** URL-encoded JSON-массив; RFC 3986 encoding выполняет HTTP-клиент. В RPC — repeated MetadataFilter. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams metadataFilters(List<MetadataFilter> value) {
        values.json("metadata_filters", value);
        return this;
    }

    /** Объединение всей группы условий метаданных. Значения: and, or. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams metadataLogic(String value) {
        values.query("metadata_logic", value);
        return this;
    }

    /** URL-encoded JSON-дерево И/ИЛИ. Не совмещается с непустым metadata_filters или metadata.*; metadata_logic применяется только к плоскому формату. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams metadataGroup(MetadataGroup value) {
        values.json("metadata_group", value);
        return this;
    }

    /** Поле сортировки; recordedAt — дата и время исходной записи, пустые значения всегда в конце. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams sortBy(String value) {
        values.query("sort_by", value);
        return this;
    }

    /** Задаёт параметр sort_direction. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams sortDirection(String value) {
        values.query("sort_direction", value);
        return this;
    }

    /** Задаёт параметр page_size. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams pageSize(Integer value) {
        values.query("page_size", value);
        return this;
    }

    /** Задаёт параметр offset. Значение null убирает параметр из запроса. */
    public ListAnalysisRunsParams offset(Integer value) {
        values.query("offset", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
