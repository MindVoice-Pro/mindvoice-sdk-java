// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Финансовые сведения для AnalysisRunDetail.
 *
 * @param tokenUsage Количество использованных токенов.
 * @param cost Полная сохранённая стоимость анализа в рублях до скидок и грантов.
 * @param tokenCost поле token_cost
 * @param estimatedCost Предварительная точная оценка стоимости.
 */
public record AnalysisRunDetailBilling(
        @JsonProperty("token_usage") TokenUsage tokenUsage,
        @JsonProperty("cost") String cost,
        @JsonProperty("token_cost") TokenCostBreakdown tokenCost,
        @JsonProperty("estimated_cost") String estimatedCost
) {}
