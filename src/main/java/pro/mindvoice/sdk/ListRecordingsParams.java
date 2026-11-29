// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

import java.math.BigDecimal;
import java.util.List;

import pro.mindvoice.sdk.model.MetadataFilter;
import pro.mindvoice.sdk.model.MetadataGroup;

/** Необязательные параметры метода {@code listRecordings}. */
public final class ListRecordingsParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public ListRecordingsParams() {}

    /** Задаёт параметр page_size. Значение null убирает параметр из запроса. */
    public ListRecordingsParams pageSize(Integer value) {
        values.query("page_size", value);
        return this;
    }

    /** Задаёт параметр offset. Значение null убирает параметр из запроса. */
    public ListRecordingsParams offset(Integer value) {
        values.query("offset", value);
        return this;
    }

    /** Задаёт параметр uploaded_from. Значение null убирает параметр из запроса. */
    public ListRecordingsParams uploadedFrom(String value) {
        values.query("uploaded_from", value);
        return this;
    }

    /** Задаёт параметр uploaded_to. Значение null убирает параметр из запроса. */
    public ListRecordingsParams uploadedTo(String value) {
        values.query("uploaded_to", value);
        return this;
    }

    /** Граница фактической даты записи; ISO 8601 с часовым поясом или дата в UTC. Значение null убирает параметр из запроса. */
    public ListRecordingsParams recordedFrom(String value) {
        values.query("recorded_from", value);
        return this;
    }

    /** Граница фактической даты записи; ISO 8601 с часовым поясом или дата в UTC. Значение null убирает параметр из запроса. */
    public ListRecordingsParams recordedTo(String value) {
        values.query("recorded_to", value);
        return this;
    }

    /** Задаёт параметр status. Значение null убирает параметр из запроса. */
    public ListRecordingsParams status(List<String> value) {
        values.query("status", value);
        return this;
    }

    /** Задаёт параметр source. Значение null убирает параметр из запроса. */
    public ListRecordingsParams source(List<String> value) {
        values.query("source", value);
        return this;
    }

    /** Задаёт параметр search. Значение null убирает параметр из запроса. */
    public ListRecordingsParams search(String value) {
        values.query("search", value);
        return this;
    }

    /** Задаёт параметр file_id. Значение null убирает параметр из запроса. */
    public ListRecordingsParams fileId(String value) {
        values.query("file_id", value);
        return this;
    }

    /** Задаёт параметр duration_from. Значение null убирает параметр из запроса. */
    public ListRecordingsParams durationFrom(Integer value) {
        values.query("duration_from", value);
        return this;
    }

    /** Задаёт параметр duration_to. Значение null убирает параметр из запроса. */
    public ListRecordingsParams durationTo(Integer value) {
        values.query("duration_to", value);
        return this;
    }

    /** Задаёт параметр size_from. Значение null убирает параметр из запроса. */
    public ListRecordingsParams sizeFrom(BigDecimal value) {
        values.query("size_from", value);
        return this;
    }

    /** Задаёт параметр size_to. Значение null убирает параметр из запроса. */
    public ListRecordingsParams sizeTo(BigDecimal value) {
        values.query("size_to", value);
        return this;
    }

    /** Задаёт параметр silence_ratio_from. Значение null убирает параметр из запроса. */
    public ListRecordingsParams silenceRatioFrom(BigDecimal value) {
        values.query("silence_ratio_from", value);
        return this;
    }

    /** Задаёт параметр silence_ratio_to. Значение null убирает параметр из запроса. */
    public ListRecordingsParams silenceRatioTo(BigDecimal value) {
        values.query("silence_ratio_to", value);
        return this;
    }

    /** Средняя громкость, LUFS; включительная нижняя граница. Значение null убирает параметр из запроса. */
    public ListRecordingsParams averageLoudnessFrom(BigDecimal value) {
        values.query("average_loudness_from", value);
        return this;
    }

    /** Средняя громкость, LUFS; включительная верхняя граница. Значение null убирает параметр из запроса. */
    public ListRecordingsParams averageLoudnessTo(BigDecimal value) {
        values.query("average_loudness_to", value);
        return this;
    }

    /** Пиковый уровень, dBFS; включительная нижняя граница. Значение null убирает параметр из запроса. */
    public ListRecordingsParams peakFrom(BigDecimal value) {
        values.query("peak_from", value);
        return this;
    }

    /** Пиковый уровень, dBFS; включительная верхняя граница. Значение null убирает параметр из запроса. */
    public ListRecordingsParams peakTo(BigDecimal value) {
        values.query("peak_to", value);
        return this;
    }

    /** Битрейт, кбит/с; включительная нижняя граница. Значение null убирает параметр из запроса. */
    public ListRecordingsParams bitrateFrom(Long value) {
        values.query("bitrate_from", value);
        return this;
    }

    /** Битрейт, кбит/с; включительная верхняя граница. Значение null убирает параметр из запроса. */
    public ListRecordingsParams bitrateTo(Long value) {
        values.query("bitrate_to", value);
        return this;
    }

    /** Клиппинг: есть, нет или нет данных. Значения: yes, no, unknown. Значение null убирает параметр из запроса. */
    public ListRecordingsParams clipping(String value) {
        values.query("clipping", value);
        return this;
    }

    /** Каналы: моно, стерео, три и более или нет данных; повторяемый параметр. Значение null убирает параметр из запроса. */
    public ListRecordingsParams channels(List<String> value) {
        values.query("channels", value);
        return this;
    }

    /** Метрики без данных; повторяемый параметр. Исключает диапазон той же метрики. Значение null убирает параметр из запроса. */
    public ListRecordingsParams audioMissing(List<String> value) {
        values.query("audio_missing", value);
        return this;
    }

    /** Нижняя включительная граница количества транскрибаций. Отсутствие параметра снимает ограничение. Значение null убирает параметр из запроса. */
    public ListRecordingsParams transcriptionsCountFrom(Long value) {
        values.query("transcriptions_count_from", value);
        return this;
    }

    /** Верхняя исключительная граница количества транскрибаций (строго меньше). Отсутствие параметра снимает ограничение. Значение null убирает параметр из запроса. */
    public ListRecordingsParams transcriptionsCountTo(Long value) {
        values.query("transcriptions_count_to", value);
        return this;
    }

    /** Нижняя включительная граница количества успешных нетестовых анализов. Отсутствие параметра снимает ограничение. Значение null убирает параметр из запроса. */
    public ListRecordingsParams analysesCountFrom(Long value) {
        values.query("analyses_count_from", value);
        return this;
    }

    /** Верхняя исключительная граница количества успешных нетестовых анализов (строго меньше). Отсутствие параметра снимает ограничение. Значение null убирает параметр из запроса. */
    public ListRecordingsParams analysesCountTo(Long value) {
        values.query("analyses_count_to", value);
        return this;
    }

    /** Поле сортировки; recordedAt — дата и время исходной записи, пустые значения всегда в конце. Значение null убирает параметр из запроса. */
    public ListRecordingsParams sortBy(String value) {
        values.query("sort_by", value);
        return this;
    }

    /** Задаёт параметр sort_direction. Значение null убирает параметр из запроса. */
    public ListRecordingsParams sortDirection(String value) {
        values.query("sort_direction", value);
        return this;
    }

    /** URL-encoded JSON-массив; RFC 3986 encoding выполняет HTTP-клиент. В RPC — repeated MetadataFilter. Значение null убирает параметр из запроса. */
    public ListRecordingsParams metadataFilters(List<MetadataFilter> value) {
        values.json("metadata_filters", value);
        return this;
    }

    /** Объединение всей группы условий метаданных. Значения: and, or. Значение null убирает параметр из запроса. */
    public ListRecordingsParams metadataLogic(String value) {
        values.query("metadata_logic", value);
        return this;
    }

    /** URL-encoded JSON-дерево И/ИЛИ. Не совмещается с непустым metadata_filters или metadata.*; metadata_logic применяется только к плоскому формату. Значение null убирает параметр из запроса. */
    public ListRecordingsParams metadataGroup(MetadataGroup value) {
        values.json("metadata_group", value);
        return this;
    }

    /** По умолчанию исключает аннулированные записи. Значения: not_annulled, annulled, all. Значение null убирает параметр из запроса. */
    public ListRecordingsParams annulmentStatus(String value) {
        values.query("annulment_status", value);
        return this;
    }

    /** Задаёт параметр only_without_transcription. Значение null убирает параметр из запроса. */
    public ListRecordingsParams onlyWithoutTranscription(Boolean value) {
        values.query("only_without_transcription", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
