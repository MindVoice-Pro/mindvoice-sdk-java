// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сводные показатели для AnalysisRunDetail.
 *
 * @param questionsCount Количество критериев.
 * @param flagsCount Число критериев с отклонениями.
 */
public record AnalysisRunDetailStatistics(
        @JsonProperty("questions_count") Integer questionsCount,
        @JsonProperty("flags_count") Integer flagsCount
) {}
