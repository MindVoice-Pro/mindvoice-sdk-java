// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение QuestionOption.
 *
 * @param key Уникальный символьный код варианта. Для нового кода требуется от 1 до 64 символов: строчные a-z, цифры и _. Прежний код можно сохранить при использовании той же версии критерия.
 * @param label Название варианта.
 * @param isCritical Вариант отмечен как отклонение в историческом определении критерия.
 */
public record QuestionOption(
        @JsonProperty("key") String key,
        @JsonProperty("label") String label,
        @JsonProperty("is_critical") Boolean isCritical
) {}
