// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Выбранная модель для AnalysisRunDetail.
 *
 * @param analysisScenarioId Идентификатор сценария анализа.
 * @param analysisScenarioVersion Версия неизменного сценария анализа.
 * @param scenarioName Название сценария.
 * @param displayName Модель либо фильтр моделей согласно типу поля.
 * @param provider Код провайдера.
 * @param snapshotId Идентификатор неизменного снимка анализа.
 */
public record AnalysisRunDetailModel(
        @JsonProperty("analysis_scenario_id") String analysisScenarioId,
        @JsonProperty("analysis_scenario_version") Integer analysisScenarioVersion,
        @JsonProperty("scenario_name") String scenarioName,
        @JsonProperty("display_name") String displayName,
        @JsonProperty("provider") String provider,
        @JsonProperty("snapshot_id") String snapshotId
) {}
