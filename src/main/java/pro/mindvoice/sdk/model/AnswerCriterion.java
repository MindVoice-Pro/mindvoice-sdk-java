// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Неизменный снимок критерия для отображения ответа и отклонения.
 *
 * @param title Название критерия.
 * @param type Тип ответа. Значения: boolean, text, list.
 * @param severity Важность отклонения. Значения: none, low, medium, high.
 * @param criterionId Постоянный идентификатор критерия Workspace в формате crit-UUID.
 * @param criterionVersion Неизменяемая версия определения критерия.
 * @param criterionCode Символьный код критерия. Для нового кода требуется от 1 до 64 символов: строчные a-z, цифры и _. Неизменённый код сохранённого критерия сверяется с его идентификатором.
 * @param flagWhen Булево значение, означающее отклонение.
 * @param options Варианты ответа из сохранённой версии сценария запуска.
 * @param groupId ID группы в этом сценарии; null для критерия без группы.
 * @param weight Сквозной порядковый номер 1..N, не коэффициент оценки.
 * @param additionalPrompt Необязательный промпт этого определения критерия; пустое значение эквивалентно отсутствию.
 */
public record AnswerCriterion(
        @JsonProperty("title") String title,
        @JsonProperty("type") String type,
        @JsonProperty("severity") String severity,
        @JsonProperty("criterion_id") String criterionId,
        @JsonProperty("criterion_version") Long criterionVersion,
        @JsonProperty("criterion_code") String criterionCode,
        @JsonProperty("flag_when") Boolean flagWhen,
        @JsonProperty("options") List<QuestionOption> options,
        @JsonProperty("group_id") String groupId,
        @JsonProperty("weight") Long weight,
        @JsonProperty("additional_prompt") String additionalPrompt
) {}
