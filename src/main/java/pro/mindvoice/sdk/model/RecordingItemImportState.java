// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Состояние импорта для RecordingItem.
 *
 * @param attemptCount Число попыток импорта.
 * @param nextAttemptAt Дата следующей попытки импорта.
 * @param errorCode Безопасный машинный код ошибки импорта.
 * @param errorMessage Безопасное пояснение ошибки импорта.
 * @param downloadedAt Дата успешного скачивания.
 */
public record RecordingItemImportState(
        @JsonProperty("attempt_count") Integer attemptCount,
        @JsonProperty("next_attempt_at") String nextAttemptAt,
        @JsonProperty("error_code") String errorCode,
        @JsonProperty("error_message") String errorMessage,
        @JsonProperty("downloaded_at") String downloadedAt
) {}
