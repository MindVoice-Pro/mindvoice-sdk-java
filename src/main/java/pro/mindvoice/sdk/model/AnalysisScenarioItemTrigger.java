// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Условия запуска для AnalysisScenarioItem.
 *
 * @param triggerType Способ запуска сценария. Значения: manual, auto, scheduled.
 * @param sourceFilter Условия отбора текстов расшифровки.
 * @param schedule Расписание, формат определяется схемой.
 */
public record AnalysisScenarioItemTrigger(
        @JsonProperty("trigger_type") String triggerType,
        @JsonProperty("source_filter") AnalysisSourceFilter sourceFilter,
        @JsonProperty("schedule") ScenarioSchedule schedule
) {}
