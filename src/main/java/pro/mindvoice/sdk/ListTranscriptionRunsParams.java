// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

import java.util.List;

import pro.mindvoice.sdk.model.MetadataFilter;
import pro.mindvoice.sdk.model.MetadataGroup;

/** Необязательные параметры метода {@code listTranscriptionRuns}. */
public final class ListTranscriptionRunsParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public ListTranscriptionRunsParams() {}

    /** Задаёт параметр recording_id. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams recordingId(String value) {
        values.query("recording_id", value);
        return this;
    }

    /** Задаёт параметр job_id. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams jobId(String value) {
        values.query("job_id", value);
        return this;
    }

    /** Задаёт параметр page_size. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams pageSize(Integer value) {
        values.query("page_size", value);
        return this;
    }

    /** Задаёт параметр offset. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams offset(Integer value) {
        values.query("offset", value);
        return this;
    }

    /** Задаёт параметр transcription_id. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams transcriptionId(String value) {
        values.query("transcription_id", value);
        return this;
    }

    /** Задаёт параметр file_id. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams fileId(String value) {
        values.query("file_id", value);
        return this;
    }

    /** Задаёт параметр search. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams search(String value) {
        values.query("search", value);
        return this;
    }

    /** Задаёт параметр status. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams status(List<String> value) {
        values.query("status", value);
        return this;
    }

    /** Задаёт параметр scenario. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams scenario(List<String> value) {
        values.query("scenario", value);
        return this;
    }

    /** Задаёт параметр model. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams model(List<String> value) {
        values.query("model", value);
        return this;
    }

    /** not_annulled — только неаннулированные (по умолчанию); annulled — только аннулированные; all — все результаты. Значения: not_annulled, annulled, all. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams annulmentStatus(String value) {
        values.query("annulment_status", value);
        return this;
    }

    /** Задаёт параметр has_summary. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams hasSummary(Boolean value) {
        values.query("has_summary", value);
        return this;
    }

    /** Задаёт параметр has_diarization. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams hasDiarization(Boolean value) {
        values.query("has_diarization", value);
        return this;
    }

    /** Показывать исходные запуски, для которых создан повтор с retry_of_id. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams includeRetried(Boolean value) {
        values.query("include_retried", value);
        return this;
    }

    /** Задаёт параметр words_from. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams wordsFrom(Integer value) {
        values.query("words_from", value);
        return this;
    }

    /** Задаёт параметр words_to. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams wordsTo(Integer value) {
        values.query("words_to", value);
        return this;
    }

    /** Задаёт параметр created_from. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams createdFrom(String value) {
        values.query("created_from", value);
        return this;
    }

    /** Задаёт параметр created_to. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams createdTo(String value) {
        values.query("created_to", value);
        return this;
    }

    /** Включительная нижняя граница даты и времени исходной записи. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams recordedFrom(String value) {
        values.query("recorded_from", value);
        return this;
    }

    /** Включительная верхняя граница даты и времени исходной записи. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams recordedTo(String value) {
        values.query("recorded_to", value);
        return this;
    }

    /** URL-encoded JSON-массив; RFC 3986 encoding выполняет HTTP-клиент. В RPC — repeated MetadataFilter. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams metadataFilters(List<MetadataFilter> value) {
        values.json("metadata_filters", value);
        return this;
    }

    /** Объединение всей группы условий метаданных. Значения: and, or. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams metadataLogic(String value) {
        values.query("metadata_logic", value);
        return this;
    }

    /** URL-encoded JSON-дерево И/ИЛИ. Не совмещается с непустым metadata_filters или metadata.*; metadata_logic применяется только к плоскому формату. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams metadataGroup(MetadataGroup value) {
        values.json("metadata_group", value);
        return this;
    }

    /** Поле сортировки; recordedAt — дата и время исходной записи, пустые значения всегда в конце. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams sortBy(String value) {
        values.query("sort_by", value);
        return this;
    }

    /** Задаёт параметр sort_direction. Значение null убирает параметр из запроса. */
    public ListTranscriptionRunsParams sortDirection(String value) {
        values.query("sort_direction", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
