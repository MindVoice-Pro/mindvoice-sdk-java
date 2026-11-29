// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Состояние обработки для RecordingItem.
 *
 * @param status Статус записи; duplicate означает отклонённый по checksum импорт без сохранённого исходника. Значения: download_pending, downloading, download_retry_wait, download_failed, duplicate, queued, processing, completed, failed, deleted.
 * @param startedAt Начало обработки файла.
 * @param finishedAt Завершение обработки файла.
 */
public record RecordingItemProcessing(
        @JsonProperty("status") String status,
        @JsonProperty("started_at") String startedAt,
        @JsonProperty("finished_at") String finishedAt
) {}
