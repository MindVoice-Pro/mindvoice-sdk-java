// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Выбранная модель для AnalysisRunItem.
 *
 * @param analysisScenarioId Идентификатор сценария анализа.
 * @param analysisScenarioVersion Версия неизменного сценария анализа.
 */
public record AnalysisRunItemModel(
        @JsonProperty("analysis_scenario_id") String analysisScenarioId,
        @JsonProperty("analysis_scenario_version") Integer analysisScenarioVersion
) {}
