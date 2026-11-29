// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Запрос запуска транскрибации.
 *
 * @param transcriptionScenarioId Идентификатор сценария распознавания.
 */
public record TranscriptionRunCreate(
        @JsonProperty("transcription_scenario_id") String transcriptionScenarioId
) {}
