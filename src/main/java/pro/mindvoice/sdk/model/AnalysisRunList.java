// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Страница анализа с общим числом строк и счётчиками статусов.
 *
 * @param runs Число запусков.
 * @param pagination Метаданные страницы.
 * @param statistics Сводные показатели.
 */
public record AnalysisRunList(
        @JsonProperty("runs") List<AnalysisRunDetail> runs,
        @JsonProperty("pagination") Pagination pagination,
        @JsonProperty("statistics") RunStatistics statistics
) {}
