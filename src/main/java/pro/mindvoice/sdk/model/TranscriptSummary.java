// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TranscriptSummary.
 *
 * @param status Состояние независимой генерации резюме. Значения: none, processing, ready, failed.
 * @param text Краткое резюме; отсутствует до получения результата.
 * @param detail Структурированное резюме; отсутствует до получения результата.
 */
public record TranscriptSummary(
        @JsonProperty("status") String status,
        @JsonProperty("text") String text,
        @JsonProperty("detail") SummaryDetail detail
) {}
