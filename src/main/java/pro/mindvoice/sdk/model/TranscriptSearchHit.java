// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TranscriptSearchHit.
 *
 * @param timeRange Смещения в исходном аудио, секунды.
 * @param confidence Уверенность поиска.
 * @param snippet Фрагмент текста совпадения.
 */
public record TranscriptSearchHit(
        @JsonProperty("time_range") TimeRange timeRange,
        @JsonProperty("confidence") BigDecimal confidence,
        @JsonProperty("snippet") String snippet
) {}
