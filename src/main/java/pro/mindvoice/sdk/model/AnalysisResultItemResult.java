// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Результат выполнения для AnalysisResultItem.
 *
 * @param answers Типизированные ответы на критерии.
 * @param isAnnulled Необратимый признак аннулирования результата; ответы и резюме сохраняются.
 * @param summary Резюме, тип определяется схемой.
 * @param criterionGroups Группы в сохранённом порядке; для результата из исторического снимка.
 */
public record AnalysisResultItemResult(
        @JsonProperty("answers") List<AnalysisAnswer> answers,
        @JsonProperty("is_annulled") Boolean isAnnulled,
        @JsonProperty("summary") String summary,
        @JsonProperty("criterion_groups") List<AnalysisCriterionGroup> criterionGroups
) {}
