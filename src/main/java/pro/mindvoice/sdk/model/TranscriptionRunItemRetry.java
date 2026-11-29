// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Повторы обработки для TranscriptionRunItem.
 *
 * @param retryOfId Исходный запуск при повторе.
 * @param retryCount Количество ручных повторов.
 * @param attemptCount Число выполненных попыток.
 * @param maxAttempts Предельное число попыток.
 * @param nextAttemptAt Следующая попытка.
 * @param retryable Разрешён ручной повтор ошибки, включая provider_result_unknown, если исходный файл доступен и преемник ещё не создан.
 */
public record TranscriptionRunItemRetry(
        @JsonProperty("retry_of_id") String retryOfId,
        @JsonProperty("retry_count") Integer retryCount,
        @JsonProperty("attempt_count") Integer attemptCount,
        @JsonProperty("max_attempts") Integer maxAttempts,
        @JsonProperty("next_attempt_at") String nextAttemptAt,
        @JsonProperty("retryable") Boolean retryable
) {}
