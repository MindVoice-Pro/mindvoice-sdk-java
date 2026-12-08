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
 * @param trimNonSpeech Сокращать участки без речи перед отправкой в STT.
 * @param vadSettings Параметры детектора и вырезания промежутков. Пропущенные поля получают значения по умолчанию.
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
        @JsonProperty("description") String description,
        @JsonProperty("trim_non_speech") Boolean trimNonSpeech,
        @JsonProperty("vad_settings") VADSettings vadSettings
) {
    /** Создаёт модель без добавленных необязательных полей. */
    public TranscriptionScenarioItem(String id, String name, String status, Boolean active, TranscriptionScenarioItemRecognition recognition, TranscriptionScenarioItemSummaryGeneration summaryGeneration, TranscriptionScenarioItemTrigger trigger, TranscriptionScenarioItemAudit audit, TranscriptionScenarioItemStatistics statistics, String description) {
        this(id, name, status, active, recognition, summaryGeneration, trigger, audit, statistics, description, null, null);
    }
}
