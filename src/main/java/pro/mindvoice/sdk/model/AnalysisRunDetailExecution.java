// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Параметры выполнения для AnalysisRunDetail.
 *
 * @param status Состояние ресурса. Значения: queued, processing, completed, failed, cancelled.
 * @param createdAt Дата создания.
 * @param isTest Платная проверка сценария.
 * @param startedAt Начало выполнения.
 * @param finishedAt Дата окончания выполнения.
 * @param failedAt Дата ошибки обработки.
 * @param cancelledAt Дата отмены.
 * @param cancelledBy Идентификатор отменившего пользователя.
 * @param worker Безопасный технический идентификатор обработчика.
 * @param processingDurationSec Длительность выполнения, секунды.
 */
public record AnalysisRunDetailExecution(
        @JsonProperty("status") String status,
        @JsonProperty("created_at") String createdAt,
        @JsonProperty("is_test") Boolean isTest,
        @JsonProperty("started_at") String startedAt,
        @JsonProperty("finished_at") String finishedAt,
        @JsonProperty("failed_at") String failedAt,
        @JsonProperty("cancelled_at") String cancelledAt,
        @JsonProperty("cancelled_by") String cancelledBy,
        @JsonProperty("worker") String worker,
        @JsonProperty("processing_duration_sec") Integer processingDurationSec
) {}
