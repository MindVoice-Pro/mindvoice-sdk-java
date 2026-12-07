package pro.mindvoice.sdk;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.json.JsonMapper;
import pro.mindvoice.sdk.model.ApiError;
import pro.mindvoice.sdk.model.ErrorResponse;
import pro.mindvoice.sdk.model.RecordingItemResponse;

/** Отправляет запросы Workspace и обрабатывает ответы API. */
final class Transport {
    static final JsonMapper JSON = JsonMapper.builder()
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)
            .enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
            .defaultPropertyInclusion(JsonInclude.Value.construct(JsonInclude.Include.NON_NULL, JsonInclude.Include.ALWAYS))
            .build();

    private static final HttpClient DEFAULT_HTTP_CLIENT = HttpClient.newBuilder()
            .followRedirects(HttpClient.Redirect.NEVER)
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    private static final int MAX_ERROR_BYTES = 64 * 1024;
    private static final String APPLICATION_JSON = "application/json";

    private final String authorization;
    private final String baseUrl;
    private final Duration timeout;
    private final HttpClient httpClient;

    /** Проверяет адрес, ключ, таймаут и политику пересылки ключа. */
    Transport(String apiKey, URI baseUrl, Duration timeout, HttpClient httpClient) {
        if (apiKey == null || apiKey.isEmpty() || apiKey.chars().anyMatch(ch -> ch < '!' || ch > '~')) {
            throw new IllegalArgumentException("Укажите допустимый API-ключ Workspace.");
        }
        if (!("https".equalsIgnoreCase(baseUrl.getScheme()) || "http".equalsIgnoreCase(baseUrl.getScheme()))
                || baseUrl.getHost() == null || baseUrl.getRawUserInfo() != null
                || baseUrl.getRawQuery() != null || baseUrl.getRawFragment() != null) {
            throw new IllegalArgumentException("Укажите HTTP(S)-адрес без логина, строки запроса и фрагмента.");
        }
        if (timeout.isNegative() || timeout.isZero()) {
            throw new IllegalArgumentException("Таймаут запроса должен быть положительным.");
        }
        if (httpClient != null && httpClient.followRedirects() != HttpClient.Redirect.NEVER) {
            throw new IllegalArgumentException("Выберите политику перенаправлений HttpClient.Redirect.NEVER.");
        }

        // Сохраняем префикс доверенного прокси и соединяем его с абсолютным путём операции.
        this.authorization = "Bearer " + apiKey;
        this.baseUrl = baseUrl.toASCIIString().replaceFirst("/+$", "");
        this.timeout = timeout;
        this.httpClient = httpClient == null ? DEFAULT_HTTP_CLIENT : httpClient;
    }

    /** Выполняет запрос с необязательным телом JSON и разбирает типизированный ответ. */
    <T> T json(String method, String path, RequestParameters parameters, Object input, Class<T> type)
            throws IOException, InterruptedException {
        BodyPublisher body = input == null ? BodyPublishers.noBody() : BodyPublishers.ofByteArray(JSON.writeValueAsBytes(input));
        return readJson(send(method, path, parameters, body, input == null ? null : APPLICATION_JSON, APPLICATION_JSON), type);
    }

    /** Открывает поток скачивания и передаёт его вызывающему коду. */
    FileResponse file(String path, RequestParameters parameters) throws IOException, InterruptedException {
        var response = send("GET", path, parameters, BodyPublishers.noBody(), null, "*/*");
        return new FileResponse(response.statusCode(), response.headers(), response.body());
    }

    /** Формирует multipart из служебных полей и потокового источника файла. */
    RecordingItemResponse upload(String path, UploadRecordingInput input) throws IOException, InterruptedException {
        String boundary = UUID.randomUUID().toString();
        StringBuilder prefix = new StringBuilder();

        // Собираем текстовые поля отдельно от потокового содержимого файла.
        if (input.description() != null) {
            part(prefix, boundary, "description", null, input.description());
        }
        if (input.metadata() != null) {
            part(prefix, boundary, "metadata", APPLICATION_JSON, JSON.writeValueAsString(input.metadata()));
        }
        if (input.recordedAt() != null) {
            part(prefix, boundary, "recorded_at", null, DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(input.recordedAt()));
        }
        if (input.retentionDays() != null) {
            part(prefix, boundary, "retention_days", null, input.retentionDays().toString());
        }
        if (input.checkDuplicates() != null) {
            part(prefix, boundary, "check_duplicates", null, input.checkDuplicates().toString());
        }

        // Имя отправляется в UTF-8 в обычном параметре filename, который читает сервер.
        String filename = input.filename().replace("\\", "\\\\").replace("\"", "\\\"");
        prefix.append("--").append(boundary).append("\r\n")
                .append("Content-Disposition: form-data; name=\"file\"; filename=\"").append(filename).append("\"\r\n")
                .append("Content-Type: ").append(input.contentType()).append("\r\n\r\n");
        var body = BodyPublishers.concat(BodyPublishers.ofString(prefix.toString()), input.file(),
                BodyPublishers.ofString("\r\n--" + boundary + "--\r\n"));
        return readJson(send("POST", path, null, body, "multipart/form-data; boundary=" + boundary, APPLICATION_JSON),
                RecordingItemResponse.class);
    }

    /** Записывает текстовую часть multipart с необязательным MIME-типом. */
    private static void part(StringBuilder multipart, String boundary, String name, String contentType, String value) {
        multipart.append("--").append(boundary).append("\r\n")
                .append("Content-Disposition: form-data; name=\"").append(name).append("\"\r\n");
        if (contentType != null) {
            multipart.append("Content-Type: ").append(contentType).append("\r\n");
        }
        multipart.append("\r\n").append(value).append("\r\n");
    }

    /** Отправляет запрос без перенаправлений и оставляет тело открытым только при успехе. */
    private HttpResponse<InputStream> send(String method, String path, RequestParameters parameters,
                                           BodyPublisher body, String contentType, String accept)
            throws IOException, InterruptedException {
        String query = parameters == null ? "" : parameters.queryString();
        URI target = URI.create(baseUrl + path + (query.isEmpty() ? "" : "?" + query));
        HttpRequest.Builder request = HttpRequest.newBuilder(target)
                .header("Authorization", authorization)
                .header("Accept", accept)
                .timeout(timeout)
                .method(method, body);
        if (contentType != null) {
            request.header("Content-Type", contentType);
        }
        if (parameters != null) {
            parameters.applyHeaders(request);
        }

        // Обрабатываем ошибки одинаково для JSON-запросов и потокового скачивания.
        var response = httpClient.send(request.build(), HttpResponse.BodyHandlers.ofInputStream());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw readError(response);
        }
        return response;
    }

    /** Декодирует единственный JSON-объект и закрывает тело ответа. */
    private static <T> T readJson(HttpResponse<InputStream> response, Class<T> type) throws IOException {
        try (InputStream body = response.body()) {
            T result = JSON.readValue(body, type);
            if (result == null) {
                throw new IOException("MindVoice вернул пустой JSON-ответ.");
            }
            return result;
        } catch (JsonProcessingException error) {
            // Сохраняем позицию ошибки без содержимого, полученного от сервера.
            var location = error.getLocation();
            String position = location == null ? "" : " (строка " + location.getLineNr() + ", столбец " + location.getColumnNr() + ")";
            throw new IOException("Некорректный JSON-ответ MindVoice" + position + ".");
        }
    }

    /** Читает ограниченный объём тела ошибки, сохраняя HTTP-статус при любом формате ответа. */
    private static ApiException readError(HttpResponse<InputStream> response) {
        ApiError error = null;
        IOException cause = null;
        try (InputStream body = response.body()) {
            byte[] bytes = body.readNBytes(MAX_ERROR_BYTES + 1);
            if (bytes.length > 0 && bytes.length <= MAX_ERROR_BYTES) {
                ErrorResponse envelope = JSON.readValue(bytes, ErrorResponse.class);
                error = envelope == null ? null : envelope.error();
            }
        } catch (JsonProcessingException ignored) {
            // Прокси и балансировщики могут вернуть HTML вместо конверта ошибки.
        } catch (IOException readError) {
            cause = readError;
        }
        return new ApiException(response.statusCode(), response.headers(), error, cause);
    }

    /** Экранирует значение одного сегмента пути API. */
    static String segment(String value) {
        if (value == null || value.isBlank() || value.equals(".") || value.equals("..")) {
            throw new IllegalArgumentException("Укажите допустимый идентификатор ресурса.");
        }
        return encode(value);
    }

    /** Кодирует значение по RFC 3986 для сегмента пути или query-параметра. */
    static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8)
                .replace("+", "%20").replace("*", "%2A").replace("%7E", "~");
    }
}
