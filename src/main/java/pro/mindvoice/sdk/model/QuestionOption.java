// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение QuestionOption.
 *
 * @param key Уникальный ключ варианта.
 * @param label Название варианта.
 * @param isCritical Вариант отмечен как отклонение в историческом определении критерия.
 */
public record QuestionOption(
        @JsonProperty("key") String key,
        @JsonProperty("label") String label,
        @JsonProperty("is_critical") Boolean isCritical
) {}
