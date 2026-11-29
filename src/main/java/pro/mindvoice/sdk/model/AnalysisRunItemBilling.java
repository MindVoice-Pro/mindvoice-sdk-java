// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Финансовые сведения для AnalysisRunItem.
 *
 * @param tokenUsage Количество использованных токенов.
 * @param cost Полная сохранённая стоимость анализа в рублях до скидок и грантов.
 * @param estimatedCost Предварительная точная оценка стоимости.
 */
public record AnalysisRunItemBilling(
        @JsonProperty("token_usage") TokenUsage tokenUsage,
        @JsonProperty("cost") String cost,
        @JsonProperty("estimated_cost") String estimatedCost
) {}
