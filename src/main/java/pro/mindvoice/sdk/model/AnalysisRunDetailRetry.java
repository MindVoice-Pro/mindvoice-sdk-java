// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Повторы обработки для AnalysisRunDetail.
 *
 * @param retryCount Количество ручных повторов.
 * @param attemptCount Число выполненных попыток.
 * @param maxAttempts Предельное число попыток.
 * @param retryable Разрешён ручной повтор ошибки, включая provider_result_unknown.
 * @param retryOfId Исходный запуск при повторе.
 * @param nextAttemptAt Следующая попытка.
 */
public record AnalysisRunDetailRetry(
        @JsonProperty("retry_count") Integer retryCount,
        @JsonProperty("attempt_count") Integer attemptCount,
        @JsonProperty("max_attempts") Integer maxAttempts,
        @JsonProperty("retryable") Boolean retryable,
        @JsonProperty("retry_of_id") String retryOfId,
        @JsonProperty("next_attempt_at") String nextAttemptAt
) {}
