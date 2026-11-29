// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Свойства файла для RecordingItem.
 *
 * @param filename Имя файла.
 * @param checksumAlgorithm Алгоритм контрольной суммы.
 * @param mimeType MIME-тип аудиофайла.
 * @param sizeBytes Размер файла в байтах.
 * @param checksum Контрольная сумма файла.
 * @param downloadUrl Авторизованный HTTP-путь скачивания; внутренний storage URL не раскрывается.
 */
public record RecordingItemFile(
        @JsonProperty("filename") String filename,
        @JsonProperty("checksum_algorithm") String checksumAlgorithm,
        @JsonProperty("mime_type") String mimeType,
        @JsonProperty("size_bytes") String sizeBytes,
        @JsonProperty("checksum") String checksum,
        @JsonProperty("download_url") String downloadUrl
) {}
