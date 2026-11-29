// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Настройки формирования резюме для TranscriptionScenarioItem.
 *
 * @param enabled Генерация резюме включена.
 * @param llmModelId LLM-модель резюме.
 * @param modelSettings Настройки LLM резюме. Таймаут не является настройкой сценария: STT всегда 600 секунд, LLM всегда 120 секунд; timeout_seconds и прежние алиасы запрещены.
 * @param advancedSettings Дополнительные настройки LLM резюме. Таймаут не является настройкой сценария: STT всегда 600 секунд, LLM всегда 120 секунд; timeout_seconds и прежние алиасы запрещены.
 */
public record TranscriptionScenarioItemSummaryGeneration(
        @JsonProperty("enabled") Boolean enabled,
        @JsonProperty("llm_model_id") String llmModelId,
        @JsonProperty("model_settings") ModelSettings modelSettings,
        @JsonProperty("advanced_settings") ProviderOptions advancedSettings
) {}
