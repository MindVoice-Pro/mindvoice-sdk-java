// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TranscriptItemResponse.
 *
 * @param transcript Типизированное представление ресурса.
 */
public record TranscriptItemResponse(
        @JsonProperty("transcript") TranscriptItem transcript
) {}
