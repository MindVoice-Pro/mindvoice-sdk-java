// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Запрос повторного импорта с необязательной заменой истёкшей ссылки.
 *
 * @param url URL или HTTP-путь согласно формату поля.
 * @param checkDuplicates Меняет проверку дублей для повторного импорта; отсутствие сохраняет прежний выбор.
 */
public record RecordingImportRetry(
        @JsonProperty("url") String url,
        @JsonProperty("check_duplicates") Boolean checkDuplicates
) {
    /** Создаёт запрос без необязательных полей. */
    public RecordingImportRetry() {
        this(null, null);
    }
}
