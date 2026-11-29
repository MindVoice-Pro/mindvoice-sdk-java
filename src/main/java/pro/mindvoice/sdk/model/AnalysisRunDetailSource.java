// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Источник данных для AnalysisRunDetail.
 *
 * @param recordingId Идентификатор аудиозаписи.
 * @param transcriptId Идентификатор текста расшифровки.
 * @param transcriptionRunId Идентификатор запуска транскрибации.
 * @param metadata Пользовательские либо доменные метаданные; известный системный контракт не скрывается здесь.
 * @param recordedAt Фактическая дата и время исходной записи; поле отсутствует, если дата не задана.
 * @param downloadUrl Защищённая ссылка на исходное аудио; отсутствует для удалённого или недоступного файла.
 * @param recordingStatus Состояние исходного файла, включая deleted.
 * @param durationSeconds Длительность, секунды.
 */
public record AnalysisRunDetailSource(
        @JsonProperty("recording_id") String recordingId,
        @JsonProperty("transcript_id") String transcriptId,
        @JsonProperty("transcription_run_id") String transcriptionRunId,
        @JsonProperty("metadata") Map<String, JsonNode> metadata,
        @JsonProperty("recorded_at") String recordedAt,
        @JsonProperty("download_url") String downloadUrl,
        @JsonProperty("recording_status") String recordingStatus,
        @JsonProperty("duration_seconds") Integer durationSeconds
) {}
