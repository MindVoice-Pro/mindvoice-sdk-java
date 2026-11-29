// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AnalysisTemplateItemResponse.
 *
 * @param template Типизированное представление ресурса.
 */
public record AnalysisTemplateItemResponse(
        @JsonProperty("template") AnalysisTemplateItem template
) {}
