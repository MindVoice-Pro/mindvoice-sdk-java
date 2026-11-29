// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Свойства файла для RecordingUpdate.
 *
 * @param filename Имя файла.
 */
public record RecordingUpdateFile(
        @JsonProperty("filename") String filename
) {
    /** Создаёт запрос без необязательных полей. */
    public RecordingUpdateFile() {
        this(null);
    }
}
