// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Cursor-страница списка аудиозаписей.
 *
 * @param recordings Типизированная коллекция результатов соответствующего домена.
 * @param pagination Метаданные страницы.
 * @param statistics Сводные показатели.
 */
public record RecordingList(
        @JsonProperty("recordings") List<RecordingItem> recordings,
        @JsonProperty("pagination") Pagination pagination,
        @JsonProperty("statistics") RecordingStatistics statistics
) {}
