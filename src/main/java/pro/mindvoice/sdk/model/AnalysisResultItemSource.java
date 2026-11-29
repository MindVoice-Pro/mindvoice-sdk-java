// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Источник данных для AnalysisResultItem.
 *
 * @param recordingId Идентификатор аудиозаписи.
 * @param analysisRunId Идентификатор запуска анализа.
 * @param transcriptionRunId Идентификатор запуска транскрибации.
 * @param analysisScenarioId Идентификатор сценария анализа.
 */
public record AnalysisResultItemSource(
        @JsonProperty("recording_id") String recordingId,
        @JsonProperty("analysis_run_id") String analysisRunId,
        @JsonProperty("transcription_run_id") String transcriptionRunId,
        @JsonProperty("analysis_scenario_id") String analysisScenarioId
) {}
