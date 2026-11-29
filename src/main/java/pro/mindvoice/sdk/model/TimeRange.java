// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TimeRange.
 *
 * @param startSeconds Начало относительно начала аудиозаписи, секунды.
 * @param endSeconds Конец относительно начала аудиозаписи, секунды; не меньше начала.
 */
public record TimeRange(
        @JsonProperty("start_seconds") BigDecimal startSeconds,
        @JsonProperty("end_seconds") BigDecimal endSeconds
) {}
