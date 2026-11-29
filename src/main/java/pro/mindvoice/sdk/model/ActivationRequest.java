// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Запрос изменения активности сценария.
 *
 * @param active Активность.
 */
public record ActivationRequest(
        @JsonProperty("active") Boolean active
) {}
