// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Ровно один вид ответа; protobuf oneof value. Список обёрнут в message, так как repeated нельзя поместить в oneof.
 *
 * @param booleanValue Булев ответ, включая false.
 * @param textValue Текстовый ответ, включая пустую строку.
 * @param selectedOptions Выбранные варианты с кодами и историческими названиями; options=[] означает отсутствие выбора.
 */
public record AnswerValue(
        @JsonProperty("boolean_value") Boolean booleanValue,
        @JsonProperty("text_value") String textValue,
        @JsonProperty("selected_options") SelectedOptions selectedOptions
) {}
