// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Локализованная неизменяемая редакция универсального критерия.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param version Версия ресурса или схемы.
 * @param category Категория услуги или шаблона.
 * @param categoryLabel Название категории.
 * @param locale Язык шаблона.
 * @param name Название.
 * @param description Описание.
 * @param question Критерий или его подпись.
 */
public record AnalysisTemplateItem(
        @JsonProperty("id") String id,
        @JsonProperty("version") Integer version,
        @JsonProperty("category") String category,
        @JsonProperty("category_label") String categoryLabel,
        @JsonProperty("locale") String locale,
        @JsonProperty("name") String name,
        @JsonProperty("description") String description,
        @JsonProperty("question") AnalysisQuestionInput question
) {}
