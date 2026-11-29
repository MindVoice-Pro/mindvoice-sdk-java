// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Запрос запуска анализа с необязательным выбором конкретного transcript.
 *
 * @param analysisScenarioId Идентификатор сценария анализа.
 * @param transcriptId Идентификатор текста расшифровки.
 */
public record AnalysisRunCreate(
        @JsonProperty("analysis_scenario_id") String analysisScenarioId,
        @JsonProperty("transcript_id") String transcriptId
) {
    /** Создаёт запрос без необязательных полей. */
    public AnalysisRunCreate(String analysisScenarioId) {
        this(analysisScenarioId, null);
    }
}
