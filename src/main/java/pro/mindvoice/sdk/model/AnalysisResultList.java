// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AnalysisResultList.
 *
 * @param results Результаты анализа.
 * @param pagination Метаданные страницы.
 */
public record AnalysisResultList(
        @JsonProperty("results") List<AnalysisResultItem> results,
        @JsonProperty("pagination") Pagination pagination
) {}
