// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение RecordingFilter.
 *
 * @param uploadedFrom Нижняя граница даты загрузки.
 * @param uploadedTo Верхняя граница загрузки; календарная дата включает весь день.
 * @param status Допустимые состояния.
 * @param source Источники загрузки. Scenario выбирает все сценарии хранилища.
 * @param search Поиск имени записи.
 * @param fileId Идентификатор записи.
 * @param durationFrom Минимум длительности, секунды.
 * @param durationTo Максимум длительности, секунды.
 * @param sizeFrom Минимум размера, МиБ.
 * @param sizeTo Максимум размера, МиБ.
 * @param silenceRatioFrom Минимальная доля тишины, проценты.
 * @param silenceRatioTo Максимальная доля тишины, проценты.
 * @param metadataFilters Условия сравнения метаданных.
 * @param onlyWithoutTranscription Только записи без текста расшифровки.
 * @param dedupPolicy Политика отбора уже обработанных файлов; действующие значения сохраняются.
 * @param metadataLogic Связь плоских условий метаданных; по умолчанию И. Значения: and, or.
 * @param metadataGroup Дерево условий И/ИЛИ; не совмещается с непустым metadata_filters.
 */
public record RecordingFilter(
        @JsonProperty("uploaded_from") String uploadedFrom,
        @JsonProperty("uploaded_to") String uploadedTo,
        @JsonProperty("status") List<String> status,
        @JsonProperty("source") List<String> source,
        @JsonProperty("search") String search,
        @JsonProperty("file_id") String fileId,
        @JsonProperty("duration_from") Integer durationFrom,
        @JsonProperty("duration_to") Integer durationTo,
        @JsonProperty("size_from") BigDecimal sizeFrom,
        @JsonProperty("size_to") BigDecimal sizeTo,
        @JsonProperty("silence_ratio_from") BigDecimal silenceRatioFrom,
        @JsonProperty("silence_ratio_to") BigDecimal silenceRatioTo,
        @JsonProperty("metadata_filters") List<MetadataFilter> metadataFilters,
        @JsonProperty("only_without_transcription") Boolean onlyWithoutTranscription,
        @JsonProperty("dedup_policy") String dedupPolicy,
        @JsonProperty("metadata_logic") String metadataLogic,
        @JsonProperty("metadata_group") MetadataGroup metadataGroup
) {}
