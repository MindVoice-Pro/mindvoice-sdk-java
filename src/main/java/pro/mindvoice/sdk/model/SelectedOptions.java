// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Выбранные варианты в порядке ответа модели, включая пустой выбор.
 *
 * @param options Выбранные варианты; пустой массив означает отсутствие выбора.
 */
public record SelectedOptions(
        @JsonProperty("options") List<SelectedOption> options
) {}
