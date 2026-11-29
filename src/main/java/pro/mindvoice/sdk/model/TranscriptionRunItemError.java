// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сведения об ошибке для TranscriptionRunItem.
 *
 * @param code Стабильный доменный код ошибки.
 * @param message Безопасное пояснение ошибки.
 * @param reason Безопасная категория причины ошибки транскрибации; старые ошибки могут её не иметь. Значения: timeout, service_unavailable, rate_limited, invalid_audio, access_denied, invalid_response, unknown.
 */
public record TranscriptionRunItemError(
        @JsonProperty("code") String code,
        @JsonProperty("message") String message,
        @JsonProperty("reason") String reason
) {}
