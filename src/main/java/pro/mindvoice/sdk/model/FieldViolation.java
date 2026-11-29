// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение FieldViolation.
 *
 * @param fieldPath Путь поля в snake_case, индексы массива через точку.
 * @param code Машинный код нарушения.
 * @param message Объяснение на русском языке.
 */
public record FieldViolation(
        @JsonProperty("field_path") String fieldPath,
        @JsonProperty("code") String code,
        @JsonProperty("message") String message
) {}
