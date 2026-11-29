// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Фактическое начало импортируемой записи.
 *
 * @param recordedAt Фактическое начало записи, ISO 8601 с часовым поясом.
 */
public record RecordingImportAudio(
        @JsonProperty("recorded_at") String recordedAt
) {
    /** Создаёт запрос без необязательных полей. */
    public RecordingImportAudio() {
        this(null);
    }
}
