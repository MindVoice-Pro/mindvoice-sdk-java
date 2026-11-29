// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Параметры выполнения для app__transcription__schemas__ScenarioExecutionItem.
 *
 * @param status Состояние ресурса.
 * @param createdAt Дата создания.
 * @param startedAt Начало выполнения.
 * @param finishedAt Дата окончания выполнения.
 * @param preparationStatus Этап подготовки пакета: ожидание, отбор и создание задач, завершение либо ошибка. Значения: pending, preparing, completed, failed.
 * @param preparationErrorCode Безопасный код ошибки подготовки пакета.
 */
public record TranscriptionScenarioExecutionItemExecution(
        @JsonProperty("status") String status,
        @JsonProperty("created_at") String createdAt,
        @JsonProperty("started_at") String startedAt,
        @JsonProperty("finished_at") String finishedAt,
        @JsonProperty("preparation_status") String preparationStatus,
        @JsonProperty("preparation_error_code") String preparationErrorCode
) {}
