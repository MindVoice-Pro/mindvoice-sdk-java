// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AnalysisScenarioItemResponse.
 *
 * @param scenario Отбор по сценариям.
 */
public record AnalysisScenarioItemResponse(
        @JsonProperty("scenario") AnalysisScenarioItem scenario
) {}
