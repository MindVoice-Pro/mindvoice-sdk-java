// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Новый или выбранный вопрос при создании сценария.
 *
 * @param title Название критерия.
 * @param type Тип критерия. Значения: boolean, text, list.
 * @param prompt Инструкция модели.
 * @param required Обязательность ответа.
 * @param flagWhen Значение булевого ответа, означающее отклонение.
 * @param severity Важность отклонения. Значения: none, low, medium, high.
 * @param options Варианты списочного критерия; ключи уникальны.
 * @param selectionMode Режим выбора. Значения: single, multiple.
 * @param allowNoAnswer Допустим пустой выбор.
 * @param id Прежнее поле идентификатора критерия; при сохранении совпадает с criterion_id в формате crit-UUID.
 * @param criterionId Постоянный идентификатор критерия Workspace в формате crit-UUID.
 * @param criterionVersion Неизменяемая версия определения критерия.
 * @param criterionCode Код критерия на момент сохранения конфигурации.
 * @param analyticsAction Решение при изменении вопроса: объединить или создать отдельный критерий; только запрос. Значения: same, new.
 * @param groupId ID группы в этом сценарии; null для критерия без группы.
 * @param weight Сквозной порядковый номер 1..N, не коэффициент оценки.
 * @param additionalPrompt Необязательный промпт этого определения критерия; пустое значение эквивалентно отсутствию.
 */
public record AnalysisQuestionInput(
        @JsonProperty("title") String title,
        @JsonProperty("type") String type,
        @JsonProperty("prompt") String prompt,
        @JsonProperty("required") Boolean required,
        @JsonProperty("flag_when") Boolean flagWhen,
        @JsonProperty("severity") String severity,
        @JsonProperty("options") List<QuestionOption> options,
        @JsonProperty("selection_mode") String selectionMode,
        @JsonProperty("allow_no_answer") Boolean allowNoAnswer,
        @JsonProperty("id") String id,
        @JsonProperty("criterion_id") String criterionId,
        @JsonProperty("criterion_version") Long criterionVersion,
        @JsonProperty("criterion_code") String criterionCode,
        @JsonProperty("analytics_action") String analyticsAction,
        @JsonProperty("group_id") String groupId,
        @JsonProperty("weight") Long weight,
        @JsonProperty("additional_prompt") String additionalPrompt
) {}
