// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Публичное представление сценария транскрибации.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param name Название.
 * @param status Состояние ресурса.
 * @param active Активность.
 * @param recognition Настройки распознавания
 * @param summaryGeneration Настройки формирования резюме
 * @param trigger Условия запуска
 * @param audit Сведения о создании и изменении
 * @param statistics Сводные показатели
 * @param description Описание.
 */
public record TranscriptionScenarioItem(
        @JsonProperty("id") String id,
        @JsonProperty("name") String name,
        @JsonProperty("status") String status,
        @JsonProperty("active") Boolean active,
        @JsonProperty("recognition") TranscriptionScenarioItemRecognition recognition,
        @JsonProperty("summary_generation") TranscriptionScenarioItemSummaryGeneration summaryGeneration,
        @JsonProperty("trigger") TranscriptionScenarioItemTrigger trigger,
        @JsonProperty("audit") TranscriptionScenarioItemAudit audit,
        @JsonProperty("statistics") TranscriptionScenarioItemStatistics statistics,
        @JsonProperty("description") String description
) {}
