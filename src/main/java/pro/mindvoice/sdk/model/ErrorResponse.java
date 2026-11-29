// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение ErrorResponse.
 *
 * @param error Безопасные сведения об ошибке.
 */
public record ErrorResponse(
        @JsonProperty("error") ApiError error
) {}
