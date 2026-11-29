// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Страница запусков с общим количеством и распределением статусов.
 *
 * @param runs Число запусков.
 * @param pagination Метаданные страницы.
 * @param statistics Сводные показатели.
 */
public record TranscriptionRunList(
        @JsonProperty("runs") List<TranscriptionRunItem> runs,
        @JsonProperty("pagination") Pagination pagination,
        @JsonProperty("statistics") RunStatistics statistics
) {}
