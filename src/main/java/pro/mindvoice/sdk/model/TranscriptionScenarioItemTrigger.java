// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Условия запуска для TranscriptionScenarioItem.
 *
 * @param triggerType Способ запуска сценария. Значения: manual, auto, scheduled.
 * @param fileFilter Условия отбора аудиозаписей.
 * @param schedule Расписание, формат определяется схемой.
 */
public record TranscriptionScenarioItemTrigger(
        @JsonProperty("trigger_type") String triggerType,
        @JsonProperty("file_filter") RecordingFilter fileFilter,
        @JsonProperty("schedule") ScenarioSchedule schedule
) {}
