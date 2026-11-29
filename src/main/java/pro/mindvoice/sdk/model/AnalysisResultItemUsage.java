// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Объём использования для AnalysisResultItem.
 *
 * @param tokenUsage Количество использованных токенов.
 */
public record AnalysisResultItemUsage(
        @JsonProperty("token_usage") TokenUsage tokenUsage
) {}
