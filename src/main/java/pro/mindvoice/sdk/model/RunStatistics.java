// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение RunStatistics.
 *
 * @param statusCounts Число запусков каждого состояния во всей отфильтрованной выборке.
 */
public record RunStatistics(
        @JsonProperty("status_counts") Map<String, Long> statusCounts
) {}
