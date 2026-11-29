// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Источник данных для AnalysisRunItem.
 *
 * @param recordingId Идентификатор аудиозаписи.
 * @param transcriptId Идентификатор текста расшифровки.
 * @param recordedAt Фактическая дата и время исходной записи; поле отсутствует, если дата не задана.
 */
public record AnalysisRunItemSource(
        @JsonProperty("recording_id") String recordingId,
        @JsonProperty("transcript_id") String transcriptId,
        @JsonProperty("recorded_at") String recordedAt
) {}
