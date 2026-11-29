// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

/** Необязательные параметры метода {@code downloadRecording}. */
public final class DownloadRecordingParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public DownloadRecordingParams() {}

    /** Один диапазон bytes=start-end, bytes=start- или bytes=-suffix Значение null убирает параметр из запроса. */
    public DownloadRecordingParams range(String value) {
        values.header("Range", value);
        return this;
    }

    /** При наличии возвращается полный файл Значение null убирает параметр из запроса. */
    public DownloadRecordingParams ifRange(String value) {
        values.header("If-Range", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
