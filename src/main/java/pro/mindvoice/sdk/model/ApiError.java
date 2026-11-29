// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Типизированное сообщение ApiError.
 *
 * @param code Стабильный доменный код; не HTTP-код и не имя исключения.
 * @param message Безопасное сообщение на русском языке.
 * @param violations Ошибки полей; пустой массив при отсутствии.
 * @param details Безопасные дополнительные сведения, например поддерживаемые форматы.
 * @param requestId Технический идентификатор обращения; без секретов и пользовательских данных.
 */
public record ApiError(
        @JsonProperty("code") String code,
        @JsonProperty("message") String message,
        @JsonProperty("violations") List<FieldViolation> violations,
        @JsonProperty("details") Map<String, JsonNode> details,
        @JsonProperty("request_id") String requestId
) {}
