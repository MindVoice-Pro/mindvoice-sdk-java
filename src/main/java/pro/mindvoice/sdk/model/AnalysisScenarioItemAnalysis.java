// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Настройки анализа для AnalysisScenarioItem.
 *
 * @param llmModelId Идентификатор LLM-модели.
 * @param questions Критерии с уникальными ключами.
 * @param modelSettings Настройки выбранной LLM-модели. Таймаут не является настройкой сценария: STT всегда 600 секунд, LLM всегда 120 секунд; timeout_seconds и прежние алиасы запрещены.
 * @param advancedSettings Дополнительные настройки выбранного провайдера. Таймаут не является настройкой сценария: STT всегда 600 секунд, LLM всегда 120 секунд; timeout_seconds и прежние алиасы запрещены.
 * @param prePrompt Инструкция перед критериями.
 * @param criterionGroups Группы в сохранённом порядке; для результата из исторического снимка.
 */
public record AnalysisScenarioItemAnalysis(
        @JsonProperty("llm_model_id") String llmModelId,
        @JsonProperty("questions") List<AnalysisQuestion> questions,
        @JsonProperty("model_settings") ModelSettings modelSettings,
        @JsonProperty("advanced_settings") ProviderOptions advancedSettings,
        @JsonProperty("pre_prompt") String prePrompt,
        @JsonProperty("criterion_groups") List<AnalysisCriterionGroup> criterionGroups
) {}
