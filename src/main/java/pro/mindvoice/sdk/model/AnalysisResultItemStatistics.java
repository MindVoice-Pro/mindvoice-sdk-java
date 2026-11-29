// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Счётчики результата анализа по историческим правилам критериев.
 *
 * @param criticalCount Количество критериев с is_critical=true; один критерий даёт не более одного отклонения.
 */
public record AnalysisResultItemStatistics(
        @JsonProperty("critical_count") Long criticalCount
) {}
