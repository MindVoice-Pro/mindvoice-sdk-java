// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Агрегированный результат пакетного запуска сценария.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param scenarioId Идентификатор сценария.
 * @param scenarioType Домен сценария.
 * @param triggerType Способ запуска сценария. Значения: manual, auto, scheduled.
 * @param execution Параметры выполнения
 * @param statistics Сводные показатели
 */
public record TranscriptionScenarioExecutionItem(
        @JsonProperty("id") String id,
        @JsonProperty("scenario_id") String scenarioId,
        @JsonProperty("scenario_type") String scenarioType,
        @JsonProperty("trigger_type") String triggerType,
        @JsonProperty("execution") TranscriptionScenarioExecutionItemExecution execution,
        @JsonProperty("statistics") TranscriptionScenarioExecutionItemStatistics statistics
) {}
