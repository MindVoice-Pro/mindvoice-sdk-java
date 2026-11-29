// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Типизированное сообщение MetadataFilter.
 *
 * @param field Ключ пользовательских метаданных.
 * @param operator Оператор сравнения. Значения: equals, not_equals, contains, exists, in, not_in, date_from, date_to, num_from, num_to.
 * @param value Значение сравнения; тип проверяется в зависимости от operator.
 * @param includeEmpty Включать отсутствующие, null и пустые строки; только для in/not_in.
 */
public record MetadataFilter(
        @JsonProperty("field") String field,
        @JsonProperty("operator") String operator,
        @JsonProperty("value") JsonNode value,
        @JsonProperty("include_empty") Boolean includeEmpty
) {
    /** Создаёт запрос без необязательных полей. */
    public MetadataFilter(String field, String operator) {
        this(field, operator, null, null);
    }
}
