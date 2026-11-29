// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AnalysisResultItemResponse.
 *
 * @param result Типизированное представление ресурса.
 */
public record AnalysisResultItemResponse(
        @JsonProperty("result") AnalysisResultItem result
) {}
