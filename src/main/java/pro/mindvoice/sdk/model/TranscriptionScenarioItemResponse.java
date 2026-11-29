// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TranscriptionScenarioItemResponse.
 *
 * @param scenario Отбор по сценариям.
 */
public record TranscriptionScenarioItemResponse(
        @JsonProperty("scenario") TranscriptionScenarioItem scenario
) {}
