// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Выбранная модель для TranscriptionRunItem.
 *
 * @param transcriptionScenarioId Идентификатор сценария распознавания.
 * @param scenarioName Название сценария.
 * @param displayName Модель либо фильтр моделей согласно типу поля.
 */
public record TranscriptionRunItemModel(
        @JsonProperty("transcription_scenario_id") String transcriptionScenarioId,
        @JsonProperty("scenario_name") String scenarioName,
        @JsonProperty("display_name") String displayName
) {}
