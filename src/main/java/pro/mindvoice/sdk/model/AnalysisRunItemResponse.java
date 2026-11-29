// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AnalysisRunItemResponse.
 *
 * @param run Типизированное представление ресурса.
 */
public record AnalysisRunItemResponse(
        @JsonProperty("run") AnalysisRunItem run
) {}
