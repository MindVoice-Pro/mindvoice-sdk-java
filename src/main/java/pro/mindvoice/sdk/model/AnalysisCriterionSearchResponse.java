// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * До пяти актуальных критериев текущего Workspace для повторного использования.
 *
 * @param criteria Найденные вопросы с постоянной идентичностью и актуальным определением.
 */
public record AnalysisCriterionSearchResponse(
        @JsonProperty("criteria") List<AnalysisQuestion> criteria
) {}
