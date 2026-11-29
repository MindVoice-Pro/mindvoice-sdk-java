// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TokenUsage.
 *
 * @param inputTokens Входные токены.
 * @param outputTokens Выходные токены.
 * @param totalTokens Всего токенов.
 * @param cachedInputTokens Закэшированные входные токены, если доступны.
 * @param reasoningTokens Токены рассуждения, если доступны.
 */
public record TokenUsage(
        @JsonProperty("input_tokens") String inputTokens,
        @JsonProperty("output_tokens") String outputTokens,
        @JsonProperty("total_tokens") String totalTokens,
        @JsonProperty("cached_input_tokens") String cachedInputTokens,
        @JsonProperty("reasoning_tokens") String reasoningTokens
) {}
