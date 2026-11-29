package pro.mindvoice.sdk;

import java.io.IOException;
import java.net.http.HttpHeaders;
import java.util.List;

import pro.mindvoice.sdk.model.ApiError;
import pro.mindvoice.sdk.model.FieldViolation;

/** Ошибка HTTP API. Данные MindVoice доступны, если сервер вернул корректный конверт ошибки. */
public final class ApiException extends IOException {
    private static final long serialVersionUID = 1L;

    private final int statusCode;
    private final HttpHeaders headers;
    private final transient ApiError error;

    /** Сохраняет статус, заголовки и разобранные данные ошибки. */
    ApiException(int statusCode, HttpHeaders headers, ApiError error, IOException cause) {
        super("MindVoice: HTTP " + statusCode, cause);
        this.statusCode = statusCode;
        this.headers = headers;
        this.error = error;
    }

    /** Возвращает HTTP-статус, включая перенаправления и ошибки прокси. */
    public int statusCode() {
        return statusCode;
    }

    /** Возвращает HTTP-заголовки ответа. */
    public HttpHeaders headers() {
        return headers;
    }

    /** Возвращает данные ошибки MindVoice либо null. */
    public ApiError error() {
        return error;
    }

    /** Возвращает доменный код ошибки либо null. */
    public String code() {
        return error == null ? null : error.code();
    }

    /** Возвращает ошибки отдельных полей либо пустой список. */
    public List<FieldViolation> violations() {
        return error == null || error.violations() == null ? List.of() : error.violations();
    }

    /** Возвращает ID запроса из JSON или HTTP-заголовка. */
    public String requestId() {
        if (error != null && error.requestId() != null && !error.requestId().isBlank()) {
            return error.requestId();
        }
        return headers.firstValue("X-Request-ID").orElse(null);
    }

    /** Возвращает значение Retry-After, если сервер его прислал. */
    public String retryAfter() {
        return headers.firstValue("Retry-After").orElse(null);
    }

    /** Возвращает значение Content-Range, если сервер его прислал. */
    public String contentRange() {
        return headers.firstValue("Content-Range").orElse(null);
    }
}
