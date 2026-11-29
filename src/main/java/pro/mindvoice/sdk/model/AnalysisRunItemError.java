// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сведения об ошибке для AnalysisRunItem.
 *
 * @param code Стабильный доменный код ошибки.
 * @param message Безопасное пояснение ошибки.
 */
public record AnalysisRunItemError(
        @JsonProperty("code") String code,
        @JsonProperty("message") String message
) {}
