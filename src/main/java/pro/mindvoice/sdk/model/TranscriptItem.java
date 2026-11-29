// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Текст расшифровки с типизированным содержимым, резюме и статистикой.
 *
 * @param id Идентификатор текста расшифровки.
 * @param recordingId Идентификатор аудиозаписи.
 * @param transcriptionRunId Идентификатор запуска транскрибации.
 * @param content Содержимое ресурса.
 * @param summary Резюме, тип определяется схемой.
 * @param statistics Сводные показатели.
 * @param isAnnulled Текст расшифровки необратимо аннулирован.
 */
public record TranscriptItem(
        @JsonProperty("id") String id,
        @JsonProperty("recording_id") String recordingId,
        @JsonProperty("transcription_run_id") String transcriptionRunId,
        @JsonProperty("content") TranscriptContent content,
        @JsonProperty("summary") TranscriptSummary summary,
        @JsonProperty("statistics") TextStatistics statistics,
        @JsonProperty("is_annulled") Boolean isAnnulled
) {}
