// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AnalysisRunDetailResponse.
 *
 * @param run Типизированное представление ресурса.
 */
public record AnalysisRunDetailResponse(
        @JsonProperty("run") AnalysisRunDetail run
) {}
