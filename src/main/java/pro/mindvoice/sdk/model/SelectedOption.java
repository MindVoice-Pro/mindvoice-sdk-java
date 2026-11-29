// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Выбранный вариант ответа из исторического снимка сценария.
 *
 * @param key Код выбранного варианта.
 * @param label Историческое название; отсутствует, если его невозможно восстановить.
 * @param isCritical Вариант отмечен как отклонение в историческом определении критерия.
 */
public record SelectedOption(
        @JsonProperty("key") String key,
        @JsonProperty("label") String label,
        @JsonProperty("is_critical") Boolean isCritical
) {}
