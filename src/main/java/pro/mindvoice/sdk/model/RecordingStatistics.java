// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение RecordingStatistics.
 *
 * @param totalCount Количество записей во всей отфильтрованной выборке.
 * @param totalSizeBytes Байты живых исходников, исключая удалённые файлы.
 * @param totalDurationSeconds Суммарная длительность отфильтрованных записей, секунды.
 * @param statusCounts Количество записей по состояниям, включая deleted.
 */
public record RecordingStatistics(
        @JsonProperty("total_count") String totalCount,
        @JsonProperty("total_size_bytes") String totalSizeBytes,
        @JsonProperty("total_duration_seconds") BigDecimal totalDurationSeconds,
        @JsonProperty("status_counts") Map<String, Long> statusCounts
) {}
