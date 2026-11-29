// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Настройки формирования резюме для AnalysisScenarioItem.
 *
 * @param enabled Генерация резюме включена.
 * @param prompt Инструкция резюме.
 * @param modelSettings Независимые параметры сэмплирования сводки; отсутствие в старом сценарии сохраняет наследование анализа. Таймаут не является настройкой сценария: STT всегда 600 секунд, LLM всегда 120 секунд; timeout_seconds и прежние алиасы запрещены.
 */
public record AnalysisScenarioItemSummaryGeneration(
        @JsonProperty("enabled") Boolean enabled,
        @JsonProperty("prompt") String prompt,
        @JsonProperty("model_settings") AnalysisSummaryModelSettings modelSettings
) {}
