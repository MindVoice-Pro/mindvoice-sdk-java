// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Публичное представление сценария анализа.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param name Название.
 * @param status Состояние ресурса.
 * @param version Версия ресурса или схемы.
 * @param active Активность.
 * @param analysis Настройки анализа
 * @param summaryGeneration Настройки формирования резюме
 * @param trigger Условия запуска
 * @param audit Сведения о создании и изменении
 * @param statistics Сводные показатели
 * @param description Описание.
 */
public record AnalysisScenarioItem(
        @JsonProperty("id") String id,
        @JsonProperty("name") String name,
        @JsonProperty("status") String status,
        @JsonProperty("version") Integer version,
        @JsonProperty("active") Boolean active,
        @JsonProperty("analysis") AnalysisScenarioItemAnalysis analysis,
        @JsonProperty("summary_generation") AnalysisScenarioItemSummaryGeneration summaryGeneration,
        @JsonProperty("trigger") AnalysisScenarioItemTrigger trigger,
        @JsonProperty("audit") AnalysisScenarioItemAudit audit,
        @JsonProperty("statistics") AnalysisScenarioItemStatistics statistics,
        @JsonProperty("description") String description
) {}
