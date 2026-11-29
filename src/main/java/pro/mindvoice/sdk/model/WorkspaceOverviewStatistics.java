// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сводные показатели для WorkspaceOverview.
 *
 * @param filesCount Число исходников.
 * @param processingCount Число элементов в обработке.
 * @param storageBytes Объём хранения, байты.
 * @param transcriptionSeconds Обработанная длительность, секунды.
 * @param completedTranscriptionsCount Число завершённых транскрибаций.
 */
public record WorkspaceOverviewStatistics(
        @JsonProperty("files_count") Integer filesCount,
        @JsonProperty("processing_count") Integer processingCount,
        @JsonProperty("storage_bytes") String storageBytes,
        @JsonProperty("transcription_seconds") BigDecimal transcriptionSeconds,
        @JsonProperty("completed_transcriptions_count") Integer completedTranscriptionsCount
) {}
