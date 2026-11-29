// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение RecordingItemResponse.
 *
 * @param recording Типизированное представление ресурса.
 */
public record RecordingItemResponse(
        @JsonProperty("recording") RecordingItem recording
) {}
