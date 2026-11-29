// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Группа одного сценария; код сохраняется при перестановке и клонировании.
 *
 * @param id поле id
 * @param code поле code
 * @param title поле title
 * @param weight Порядковый номер группы, не коэффициент оценки.
 */
public record AnalysisCriterionGroup(
        @JsonProperty("id") String id,
        @JsonProperty("code") String code,
        @JsonProperty("title") String title,
        @JsonProperty("weight") Long weight
) {}
