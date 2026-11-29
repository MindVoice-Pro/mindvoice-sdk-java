// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Раздельные точные стоимости входных и выходных токенов.
 *
 * @param inputCost Стоимость входных токенов после тарификации.
 * @param outputCost Стоимость выходных токенов после тарификации.
 * @param currency Валюта расчёта.
 */
public record TokenCostBreakdown(
        @JsonProperty("input_cost") String inputCost,
        @JsonProperty("output_cost") String outputCost,
        @JsonProperty("currency") String currency
) {}
