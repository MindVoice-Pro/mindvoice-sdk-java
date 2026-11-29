// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Настройки распознавания для TranscriptionScenarioItem.
 *
 * @param provider Код провайдера.
 * @param modelId Идентификатор модели.
 * @param sttModelId Идентификатор STT-модели.
 * @param settings Настройки модели. Таймаут не является настройкой сценария: STT всегда 600 секунд, LLM всегда 120 секунд; timeout_seconds и прежние алиасы запрещены.
 * @param advancedSettings Дополнительные настройки выбранного провайдера. Таймаут не является настройкой сценария: STT всегда 600 секунд, LLM всегда 120 секунд; timeout_seconds и прежние алиасы запрещены.
 */
public record TranscriptionScenarioItemRecognition(
        @JsonProperty("provider") String provider,
        @JsonProperty("model_id") String modelId,
        @JsonProperty("stt_model_id") String sttModelId,
        @JsonProperty("settings") RecognitionSettings settings,
        @JsonProperty("advanced_settings") ProviderOptions advancedSettings
) {}
