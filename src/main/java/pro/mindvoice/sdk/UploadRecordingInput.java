package pro.mindvoice.sdk;

import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.nio.file.Path;
import java.time.OffsetDateTime;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.regex.Pattern;

/**
 * Поток и поля загрузки аудиозаписи.
 *
 * @param file источник байтов файла
 * @param filename имя с расширением
 * @param contentType MIME-тип аудио
 * @param metadata метаданные либо null
 * @param recordedAt фактическое время начала записи либо null
 * @param retentionDays срок хранения в днях либо null
 * @param checkDuplicates решение о проверке дубликатов либо null для настройки сервера
 * @param description описание записи в обычном тексте или Markdown либо null
 */
public record UploadRecordingInput(BodyPublisher file, String filename, String contentType,
                                   Map<String, ?> metadata, OffsetDateTime recordedAt,
                                   Integer retentionDays, Boolean checkDuplicates, String description) {
    private static final String TOKEN = "[A-Za-z0-9!#$%&'*+.^_`|~-]+";
    private static final Pattern MIME_TYPE = Pattern.compile(TOKEN + "/" + TOKEN
            + "(?: *; *" + TOKEN + "=(?:" + TOKEN + "|\"(?:[^\"\\\\]|\\\\.)*\"))*");

    /** Проверяет наличие потока и безопасность заголовков части multipart. */
    public UploadRecordingInput {
        Objects.requireNonNull(file, "Укажите источник аудиофайла.");
        if (filename == null || filename.isBlank() || filename.codePoints().anyMatch(Character::isISOControl)) {
            throw new IllegalArgumentException("Укажите допустимое имя файла.");
        }
        if (contentType == null || contentType.chars().anyMatch(ch -> ch < ' ' || ch > '~')
                || !MIME_TYPE.matcher(contentType).matches()) {
            throw new IllegalArgumentException("Укажите MIME-тип аудио, например audio/mpeg.");
        }
    }

    /** Создаёт запрос загрузки без описания записи. */
    public UploadRecordingInput(BodyPublisher file, String filename, String contentType,
                                Map<String, ?> metadata, OffsetDateTime recordedAt,
                                Integer retentionDays, Boolean checkDuplicates) {
        this(file, filename, contentType, metadata, recordedAt, retentionDays, checkDuplicates, null);
    }

    /** Подготавливает локальный файл для потоковой отправки средствами HTTP-клиента. */
    public static UploadRecordingInput fromPath(Path path, String contentType) throws IOException {
        return new UploadRecordingInput(BodyPublishers.ofFile(path), path.getFileName().toString(),
                contentType, null, null, null, null);
    }

    /** Использует поставщика, открывающего новый поток при каждом обращении HTTP-клиента. */
    public static UploadRecordingInput fromStream(Supplier<? extends InputStream> stream, String filename,
                                                  String contentType) {
        Objects.requireNonNull(stream, "Укажите поставщик потока.");
        return new UploadRecordingInput(BodyPublishers.ofInputStream(stream::get), filename,
                contentType, null, null, null, null);
    }
}
