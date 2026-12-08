package pro.mindvoice.sdk;

import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest.BodyPublishers;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import com.fasterxml.jackson.databind.node.BooleanNode;
import com.fasterxml.jackson.databind.node.NullNode;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import pro.mindvoice.sdk.model.AnalysisRunCreate;
import pro.mindvoice.sdk.model.MetadataFilter;
import pro.mindvoice.sdk.model.RecordingImport;
import pro.mindvoice.sdk.model.RecordingImportFile;
import pro.mindvoice.sdk.model.RecordingUpdate;
import pro.mindvoice.sdk.model.TranscriptionRunCreate;
import pro.mindvoice.sdk.model.WorkspaceItem;

/** Проверяет клиент через локальный HTTP-сервер с управляемыми ответами. */
@Timeout(10)
class ClientTest {
    private static final String KEY = "ws-sk-test";
    private static final String EMPTY_PAGE = """
            {"recordings":[],"pagination":{"page_size":25,"offset":0,"total_count":0}}
            """;

    private HttpServer server;

    /** Закрывает локальный сервер после проверки. */
    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    /** Проверяет основной адрес, публичную фабрику и валидацию параметров клиента. */
    @Test
    void validatesConfiguration() {
        assertEquals("https://api.mindvoice.pro", Client.DEFAULT_BASE_URL.toString());
        new Client(KEY);
        assertThrows(IllegalArgumentException.class, () -> new Client(""));
        assertThrows(IllegalArgumentException.class, () -> new Client("token with space"));
        assertThrows(IllegalArgumentException.class, () -> new Client("token\r\nHeader: value"));
        assertThrows(IllegalArgumentException.class, () -> Client.builder(KEY).requestTimeout(Duration.ZERO).build());
        assertThrows(IllegalArgumentException.class, () -> Client.builder(KEY).baseUrl(URI.create("ftp://example.test")).build());
        assertThrows(IllegalArgumentException.class, () -> Client.builder(KEY).baseUrl(URI.create("https://a@b.test")).build());
        assertThrows(IllegalArgumentException.class, () -> Client.builder(KEY).baseUrl(URI.create("https://b.test?")).build());
        assertThrows(IllegalArgumentException.class, () -> Client.builder(KEY).baseUrl(URI.create("https://b.test#")).build());
        assertThrows(IllegalArgumentException.class, () -> Client.builder(KEY)
                .httpClient(HttpClient.newBuilder().followRedirects(HttpClient.Redirect.ALWAYS).build()).build());
    }

    /** Проверяет Bearer, префикс URL и декодирование аватара при наличии неизвестного поля. */
    @Test
    void listsWorkspaces() throws Exception {
        var request = new AtomicReference<CapturedRequest>();
        Client client = serve(exchange -> {
            request.set(CapturedRequest.read(exchange));
            reply(exchange, 200, """
                    {"workspaces":[{"id":"ws-1","name":"Моё пространство",
                    "avatar_url":"/v1/workspaces/ws-1/avatar?v=2","new_field":true}]}
                    """);
        });

        var workspace = client.listWorkspaces().workspaces().get(0);
        assertEquals("ws-1", workspace.id());
        assertEquals("Моё пространство", workspace.name());
        assertEquals("/v1/workspaces/ws-1/avatar?v=2", workspace.avatarUrl());
        assertEquals("/proxy/v1/workspaces", request.get().uri().getRawPath());
        assertEquals("GET", request.get().method());
        assertEquals("Bearer " + KEY, request.get().authorization());
    }

    /** Проверяет прежний конструктор пространства без обязательного указания аватара. */
    @Test
    void createsWorkspaceItemWithPreviousConstructor() {
        var workspace = new WorkspaceItem("ws-1", "Моё пространство", null, null, "Описание", "sub-1");
        assertEquals("Описание", workspace.description());
        assertEquals("sub-1", workspace.subscriberId());
        assertNull(workspace.avatarUrl());
    }

    /** Проверяет кодирование сегментов, пустых строк, повторяющихся ключей и JSON-фильтров. */
    @Test
    void serializesQueryParameters() throws Exception {
        var request = new AtomicReference<CapturedRequest>();
        Client client = serve(exchange -> {
            request.set(CapturedRequest.read(exchange));
            reply(exchange, 200, EMPTY_PAGE);
        });
        var params = new ListRecordingsParams().pageSize(25).offset(0)
                .search("звонок + #/&").onlyWithoutTranscription(false).status(List.of("completed", "failed"))
                .source(List.of("Scenario", "API")).channels(List.of("3+")).metadataFilters(List.of(
                        new MetadataFilter("opt_in", "equals", BooleanNode.FALSE, null)));

        var page = client.listRecordings("ws/A?", params);
        var uri = request.get().uri();
        assertEquals("/proxy/v1/workspaces/ws%2FA%3F/recordings", uri.getRawPath());
        assertTrue(uri.getRawQuery().contains("%2B"));
        List<String> pairs = Arrays.stream(uri.getRawQuery().split("&"))
                .map(value -> URLDecoder.decode(value, UTF_8)).toList();
        assertTrue(pairs.containsAll(List.of("page_size=25", "offset=0", "search=звонок + #/&",
                "only_without_transcription=false", "status=completed", "status=failed", "channels=3+",
                "source=Scenario", "source=API")));
        String filter = pairs.stream().filter(value -> value.startsWith("metadata_filters=")).findFirst().orElseThrow();
        var json = Transport.JSON.readTree(filter.substring("metadata_filters=".length()));
        assertEquals("opt_in", json.get(0).get("field").asText());
        assertFalse(json.get(0).get("value").asBoolean());
        assertEquals(0L, page.pagination().totalCount());

        // Очищаем параметр и проверяем отсутствие query при вызове без фильтров.
        client.listRecordings("ws", new ListRecordingsParams().search("").offset(0).offset(null));
        assertEquals("search=", request.get().uri().getRawQuery());
        client.listRecordings("ws");
        assertNull(request.get().uri().getRawQuery());
        assertThrows(IllegalArgumentException.class, () -> client.listRecordings(".."));
    }

    /** Проверяет HTTP-методы и тела импорта, редактирования и запуска обработки. */
    @Test
    void sendsTypedBodies() throws Exception {
        String description = "## Звонок\n- Обсудили доставку";
        var request = new AtomicReference<CapturedRequest>();
        Client client = serve(exchange -> {
            request.set(CapturedRequest.read(exchange));
            reply(exchange, request.get().uri().getPath().endsWith("/import") ? 202 : 200,
                    """
                    {"recording":{"id":"fl-1","description":"## Звонок\\n- Обсудили доставку"},"run":{"id":"run-1"}}
                    """);
        });
        var source = new RecordingImportFile("https://example.test/file.mp3");
        assertNull(new RecordingImport(source, null, null, null, false).description());
        var input = new RecordingImport(source, description,
                Map.of("explicit_null", NullNode.getInstance()), null, null, false);
        var imported = client.importRecording("ws", input).recording();
        assertEquals("fl-1", imported.id());
        assertEquals(description, imported.description());
        assertEquals("/proxy/v1/workspaces/ws/recordings/import", request.get().uri().getPath());
        assertEquals("POST", request.get().method());
        assertEquals("application/json", request.get().contentType());
        var payload = Transport.JSON.readTree(request.get().body());
        assertEquals("https://example.test/file.mp3", payload.get("file").get("url").asText());
        assertEquals(description, payload.get("description").asText());
        assertTrue(payload.get("metadata").get("explicit_null").isNull());
        assertFalse(payload.get("check_duplicates").asBoolean());
        assertFalse(payload.has("storage"));

        // Отсутствующее поле под маской сбрасывается сервером.
        client.updateRecording("ws", "fl-1", new RecordingUpdate("metadata"));
        assertEquals("PATCH", request.get().method());
        assertEquals("{\"update_mask\":\"metadata\"}", new String(request.get().body(), UTF_8));

        assertEquals("run-1", client.startTranscriptionRun("ws", "fl-1", new TranscriptionRunCreate("sct-1")).run().id());
        assertTrue(request.get().uri().getPath().endsWith("/fl-1/transcription-runs"));
        assertEquals("sct-1", Transport.JSON.readTree(request.get().body()).get("transcription_scenario_id").asText());
        assertEquals("run-1", client.startAnalysisRun("ws", "fl-1", new AnalysisRunCreate("sca-1", "transcript")).run().id());
        assertTrue(request.get().uri().getPath().endsWith("/fl-1/analysis-runs"));
        assertEquals("transcript", Transport.JSON.readTree(request.get().body()).get("transcript_id").asText());
    }

    /** Проверяет ленивое открытие потока и кодирование частей multipart без повреждения байтов файла. */
    @Test
    void uploadsMultipart() throws Exception {
        String description = "## Звонок\n- Обсудили доставку";
        var request = new AtomicReference<CapturedRequest>();
        Client client = serve(exchange -> {
            request.set(CapturedRequest.read(exchange));
            reply(exchange, 200, "{\"recording\":{\"id\":\"fl-1\"}}");
        });

        byte[] audio = {0, 1, (byte) 255, 3};
        var opened = new AtomicBoolean();
        var file = BodyPublishers.ofInputStream(() -> {
            opened.set(true);
            return new ByteArrayInputStream(audio);
        });
        var input = new UploadRecordingInput(file, "Звонок \"1\".mp3", "audio/mpeg",
                Map.of("source", "звонок"), OffsetDateTime.parse("2026-11-29T11:00:00+03:00"), 3, false, description);
        assertFalse(opened.get());
        assertEquals("fl-1", client.uploadRecording("ws", input).recording().id());
        assertTrue(opened.get());

        // Сопоставляем границу из заголовка с телом и отдельно сравниваем исходные байты файла.
        var captured = request.get();
        String boundary = captured.contentType().split("boundary=")[1];
        String multipart = new String(captured.body(), java.nio.charset.StandardCharsets.ISO_8859_1);
        int dataOffset = multipart.indexOf("Content-Type: audio/mpeg\r\n\r\n") + "Content-Type: audio/mpeg\r\n\r\n".length();
        assertTrue(dataOffset > "Content-Type: audio/mpeg\r\n\r\n".length());
        String prefix = new String(captured.body(), 0, dataOffset, UTF_8);
        assertTrue(prefix.startsWith("--" + boundary + "\r\n"));
        assertTrue(prefix.contains("name=\"description\"\r\n\r\n" + description + "\r\n"));
        assertTrue(prefix.contains("filename=\"Звонок \\\"1\\\".mp3\""));
        assertTrue(prefix.contains("name=\"metadata\"\r\nContent-Type: application/json\r\n\r\n{\"source\":\"звонок\"}"));
        assertTrue(prefix.contains("name=\"recorded_at\"\r\n\r\n2026-11-29T11:00:00+03:00"));
        assertTrue(prefix.contains("name=\"retention_days\"\r\n\r\n3"));
        assertTrue(prefix.contains("name=\"check_duplicates\"\r\n\r\nfalse"));
        assertArrayEquals(audio, Arrays.copyOfRange(captured.body(), dataOffset, dataOffset + audio.length));
        assertEquals("\r\n--" + boundary + "--\r\n", new String(captured.body(), dataOffset + audio.length,
                captured.body().length - dataOffset - audio.length, UTF_8));
        assertThrows(IllegalArgumentException.class, () -> UploadRecordingInput.fromStream(
                () -> new ByteArrayInputStream(audio), "file\r\nX-Other: value", "audio/mpeg"));
    }

    /** Проверяет, что загрузка исходника возвращает поток до получения всего тела. */
    @Test
    void streamsRecordingWithRangeHeaders() throws Exception {
        var request = new AtomicReference<CapturedRequest>();
        var finish = new CountDownLatch(1);
        Client client = serve(exchange -> {
            request.set(CapturedRequest.read(exchange));
            exchange.getResponseHeaders().set("Content-Range", "bytes 2-5/8");
            exchange.sendResponseHeaders(206, 4);
            try (var output = exchange.getResponseBody()) {
                output.write('a');
                output.flush();
                try {
                    if (finish.await(4, TimeUnit.SECONDS)) {
                        output.write("bcd".getBytes(UTF_8));
                    }
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        try (var response = client.downloadRecording("ws", "fl-1",
                new DownloadRecordingParams().range("bytes=2-5").ifRange("\"version\""))) {
            assertEquals(206, response.statusCode());
            assertEquals(4, response.contentLength());
            assertEquals("bytes 2-5/8", response.headers().firstValue("Content-Range").orElseThrow());
            assertEquals("bytes=2-5", request.get().range());
            assertEquals("\"version\"", request.get().ifRange());
            assertEquals('a', response.body().read());
            finish.countDown();
            assertArrayEquals("bcd".getBytes(UTF_8), response.body().readAllBytes());
        } finally {
            finish.countDown();
        }
    }

    /** Проверяет экспорт текста со значением перечисления и заголовками файла. */
    @Test
    void exportsTranscript() throws Exception {
        var request = new AtomicReference<CapturedRequest>();
        Client client = serve(exchange -> {
            request.set(CapturedRequest.read(exchange));
            exchange.getResponseHeaders().set("Content-Disposition", "attachment; filename=transcript.txt");
            reply(exchange, 200, "Текст расшифровки");
        });

        try (var response = client.exportTranscript("ws", "trn-1", TranscriptFormat.TXT_TIMESTAMPS)) {
            assertEquals("format=txt_timestamps", request.get().uri().getRawQuery());
            assertTrue(request.get().uri().getRawPath().endsWith("/trn-1/transcript/export"));
            assertEquals("attachment; filename=transcript.txt", response.headers().firstValue("Content-Disposition").orElseThrow());
            assertEquals("Текст расшифровки", new String(response.body().readAllBytes(), UTF_8));
        }
    }

    /** Проверяет точность динамических JSON-значений в моделях. */
    @Test
    void preservesMetadataValues() throws Exception {
        Client client = serve(exchange -> reply(exchange, 200, """
                {"recording":{"id":"fl-1","metadata":{
                    "integer":9223372036854775808,"decimal":0.1234567890123456789,"explicit_null":null}}}
                """));

        var metadata = client.getRecording("ws", "fl-1").recording().metadata();
        assertEquals("9223372036854775808", metadata.get("integer").asText());
        assertEquals("0.1234567890123456789", metadata.get("decimal").asText());
        assertTrue(metadata.get("explicit_null").isNull());
    }

    /** Проверяет поля ошибки API и приоритет ID запроса из JSON. */
    @Test
    void exposesApiErrors() throws Exception {
        Client client = serve(exchange -> {
            exchange.getResponseHeaders().set("X-Request-ID", "header-id");
            exchange.getResponseHeaders().set("Retry-After", "7");
            reply(exchange, 429, """
                    {"error":{"code":"rate_limit","message":"Повторите позже.","request_id":"body-id",
                    "violations":[{"field_path":"page_size","code":"invalid","message":"Превышен лимит."}]}}
                    """);
        });
        ApiException failure = assertThrows(ApiException.class, client::listWorkspaces);
        assertEquals(429, failure.statusCode());
        assertEquals("rate_limit", failure.code());
        assertEquals("body-id", failure.requestId());
        assertEquals("7", failure.retryAfter());
        assertEquals("page_size", failure.violations().get(0).fieldPath());
        assertEquals("Повторите позже.", failure.error().message());
    }

    /** Проверяет HTTP-статус файловой ошибки, большой ответ прокси и ID из заголовка. */
    @Test
    void preservesNonJsonFileError() throws Exception {
        Client client = serve(exchange -> {
            exchange.getResponseHeaders().set("X-Request-ID", "header-id");
            exchange.getResponseHeaders().set("Content-Range", "bytes */8");
            reply(exchange, 416, "<html>" + "x".repeat(100_000));
        });
        var failure = assertThrows(ApiException.class, () -> client.downloadRecording("ws", "bad-id"));
        assertEquals(416, failure.statusCode());
        assertNull(failure.error());
        assertEquals("header-id", failure.requestId());
        assertEquals("bytes */8", failure.contentRange());
    }

    /** Проверяет, что ключ не пересылается при HTTP-перенаправлении. */
    @Test
    void doesNotFollowRedirects() throws Exception {
        var redirected = new AtomicBoolean();
        Client client = serve(exchange -> {
            if (exchange.getRequestURI().getPath().equals("/next")) {
                redirected.set(true);
                reply(exchange, 200, "{\"workspaces\":[]}");
            } else {
                exchange.getResponseHeaders().set("Location", "/next");
                reply(exchange, 302, "");
            }
        });

        assertEquals(302, assertThrows(ApiException.class, client::listWorkspaces).statusCode());
        assertFalse(redirected.get());
    }

    /** Проверяет отклонение null и нескольких JSON-документов в успешном ответе. */
    @Test
    void rejectsInvalidSuccessBodies() throws Exception {
        var body = new AtomicReference<>("null");
        Client client = serve(exchange -> reply(exchange, 200, body.get()));
        assertThrows(IOException.class, client::listWorkspaces);
        body.set("{\"workspaces\":[]} {\"workspaces\":[]}");
        assertThrows(IOException.class, client::listWorkspaces);
    }

    /** Запускает сервер на свободном порту и настраивает клиент для его префикса. */
    private Client serve(HttpHandler handler) throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", handler);
        server.start();
        return Client.builder(KEY).baseUrl(URI.create("http://127.0.0.1:" + server.getAddress().getPort() + "/proxy/"))
                .requestTimeout(Duration.ofSeconds(4)).build();
    }

    /** Отправляет подготовленное тело и завершает ответ сервера. */
    private static void reply(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(UTF_8);
        exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);
        try (var output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }

    /** Сохраняет данные запроса для проверок на стороне теста. */
    private record CapturedRequest(URI uri, String method, String authorization, String contentType, byte[] body,
                                   String range, String ifRange) {
        /** Читает HTTP-запрос целиком на стороне тестового сервера. */
        static CapturedRequest read(HttpExchange exchange) throws IOException {
            try (var input = exchange.getRequestBody()) {
                var headers = exchange.getRequestHeaders();
                return new CapturedRequest(exchange.getRequestURI(), exchange.getRequestMethod(),
                        headers.getFirst("Authorization"), headers.getFirst("Content-Type"), input.readAllBytes(),
                        headers.getFirst("Range"), headers.getFirst("If-Range"));
            }
        }
    }
}
