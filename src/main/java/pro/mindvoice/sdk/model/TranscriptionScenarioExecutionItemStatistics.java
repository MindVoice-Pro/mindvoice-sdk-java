// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сводные показатели для app__transcription__schemas__ScenarioExecutionItem.
 *
 * @param totalCount Количество элементов выборки.
 * @param queuedCount Число элементов в очереди.
 * @param processingCount Число элементов в обработке.
 * @param completedCount Количество успешно завершённых элементов.
 * @param failedCount Число ошибочных элементов.
 * @param durationSeconds Длительность, секунды.
 * @param processedDurationSeconds Обработанная длительность, секунды.
 * @param preparationTotalCount Размер снимка файлов; поле отсутствует до завершения отбора.
 * @param preparationProcessedCount Число проверенных файлов снимка, включая пропущенные.
 * @param preparationSkippedCount Число файлов, ставших недоступными для запуска во время подготовки.
 */
public record TranscriptionScenarioExecutionItemStatistics(
        @JsonProperty("total_count") Integer totalCount,
        @JsonProperty("queued_count") Integer queuedCount,
        @JsonProperty("processing_count") Integer processingCount,
        @JsonProperty("completed_count") Integer completedCount,
        @JsonProperty("failed_count") Integer failedCount,
        @JsonProperty("duration_seconds") Integer durationSeconds,
        @JsonProperty("processed_duration_seconds") Long processedDurationSeconds,
        @JsonProperty("preparation_total_count") Integer preparationTotalCount,
        @JsonProperty("preparation_processed_count") Integer preparationProcessedCount,
        @JsonProperty("preparation_skipped_count") Integer preparationSkippedCount
) {}
