// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Параметры аудиозаписи для RecordingUpdate.
 *
 * @param recordedAt Время записи разговора.
 */
public record RecordingUpdateAudio(
        @JsonProperty("recorded_at") String recordedAt
) {
    /** Создаёт запрос без необязательных полей. */
    public RecordingUpdateAudio() {
        this(null);
    }
}
