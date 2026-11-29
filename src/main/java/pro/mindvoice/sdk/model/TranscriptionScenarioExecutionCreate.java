// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Запрос пакетного запуска сценария транскрибации.
 *
 * @param recordingIds Явно выбранные записи; отсутствие означает отбор по сценарию.
 * @param idempotencyKey Ключ повторяемой операции в прежней области уникальности; повтор не создаёт новое выполнение.
 */
public record TranscriptionScenarioExecutionCreate(
        @JsonProperty("recording_ids") List<String> recordingIds,
        @JsonProperty("idempotency_key") String idempotencyKey
) {
    /** Создаёт запрос без необязательных полей. */
    public TranscriptionScenarioExecutionCreate() {
        this(null, null);
    }
}
