// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Типизированное сообщение ProviderOptions.
 *
 * @param values Параметры конкретного провайдера; схема проверяется по каталогу выбранной модели.
 */
public record ProviderOptions(
        @JsonProperty("values") Map<String, JsonNode> values
) {}
