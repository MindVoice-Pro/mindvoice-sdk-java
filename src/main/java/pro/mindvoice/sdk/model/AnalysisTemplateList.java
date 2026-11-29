// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Актуальные редакции каталога с учётом выбранной категории.
 *
 * @param templates Типизированная коллекция результатов соответствующего домена.
 * @param pagination Метаданные страницы.
 */
public record AnalysisTemplateList(
        @JsonProperty("templates") List<AnalysisTemplateItem> templates,
        @JsonProperty("pagination") Pagination pagination
) {}
