// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Свойства файла для RecordingImport.
 *
 * @param url URL или HTTP-путь согласно формату поля.
 * @param filename Имя файла.
 */
public record RecordingImportFile(
        @JsonProperty("url") String url,
        @JsonProperty("filename") String filename
) {
    /** Создаёт запрос без необязательных полей. */
    public RecordingImportFile(String url) {
        this(url, null);
    }
}
