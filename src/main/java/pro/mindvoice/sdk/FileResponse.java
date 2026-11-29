package pro.mindvoice.sdk;

import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpHeaders;

/** Файловый HTTP-ответ. Закрывайте его после использования через try-with-resources. */
public final class FileResponse implements AutoCloseable {
    private final int statusCode;
    private final HttpHeaders headers;
    private final InputStream body;

    /** Принимает открытое тело и метаданные успешного ответа. */
    FileResponse(int statusCode, HttpHeaders headers, InputStream body) {
        this.statusCode = statusCode;
        this.headers = headers;
        this.body = body;
    }

    /** Возвращает HTTP-статус, в том числе 206 для частичного ответа. */
    public int statusCode() {
        return statusCode;
    }

    /** Возвращает HTTP-заголовки, включая Content-Disposition и Content-Range. */
    public HttpHeaders headers() {
        return headers;
    }

    /** Возвращает длину тела в байтах либо -1, если она неизвестна. */
    public long contentLength() {
        return headers.firstValueAsLong("Content-Length").orElse(-1L);
    }

    /** Возвращает открытый поток данных файла. */
    public InputStream body() {
        return body;
    }

    /** Закрывает поток HTTP-ответа. */
    @Override
    public void close() throws IOException {
        body.close();
    }
}
