// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Типизированное сообщение RecognitionSettings.
 *
 * @param language Код языка распознавания.
 * @param diarization Разделение по говорящим.
 * @param punctuation Автоматическая пунктуация.
 * @param providerOptions Разрешённые параметры STT, не вошедшие в общие поля. Существующие ключи сохраняются.
 */
public record RecognitionSettings(
        @JsonProperty("language") String language,
        @JsonProperty("diarization") Boolean diarization,
        @JsonProperty("punctuation") Boolean punctuation,
        @JsonProperty("provider_options") Map<String, JsonNode> providerOptions
) {}
