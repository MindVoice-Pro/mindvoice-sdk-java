// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Типизированное сообщение ModelSettings.
 *
 * @param temperature Температура генерации; допустимый диапазон определяется моделью.
 * @param topP Параметр top-p.
 * @param providerOptions Остальные разрешённые параметры выбранной модели, проверяемые её каталогом.
 */
public record ModelSettings(
        @JsonProperty("temperature") BigDecimal temperature,
        @JsonProperty("top_p") BigDecimal topP,
        @JsonProperty("provider_options") Map<String, JsonNode> providerOptions
) {}
