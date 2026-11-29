// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Хранение и срок удаления для RecordingImport.
 *
 * @param retentionDays Срок хранения, дни.
 */
public record RecordingImportStorage(
        @JsonProperty("retention_days") Integer retentionDays
) {
    /** Создаёт запрос без необязательных полей. */
    public RecordingImportStorage() {
        this(null);
    }
}
