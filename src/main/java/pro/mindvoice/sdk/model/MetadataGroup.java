// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Группа условий метаданных; максимум 5 уровней, 100 условий и 200 узлов.
 *
 * @param conditions поле conditions
 * @param logic поле logic Значения: and, or.
 */
public record MetadataGroup(
        @JsonProperty("conditions") List<JsonNode> conditions,
        @JsonProperty("logic") String logic
) {
    /** Создаёт запрос без необязательных полей. */
    public MetadataGroup(List<JsonNode> conditions) {
        this(conditions, null);
    }
}
