// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение app__transcription__schemas__ScenarioExecutionItemResponse.
 *
 * @param execution Состояние выполнения.
 */
public record TranscriptionScenarioExecutionItemResponse(
        @JsonProperty("execution") TranscriptionScenarioExecutionItem execution
) {}
