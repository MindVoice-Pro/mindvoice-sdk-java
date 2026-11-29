// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сводные показатели для RecordingItem.
 *
 * @param transcriptionsCount Число текстов расшифровки записи.
 * @param analysesCount Число успешно завершённых нетестовых запусков анализа записи.
 */
public record RecordingItemStatistics(
        @JsonProperty("transcriptions_count") Integer transcriptionsCount,
        @JsonProperty("analyses_count") Integer analysesCount
) {}
