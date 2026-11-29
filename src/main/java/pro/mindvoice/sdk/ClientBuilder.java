package pro.mindvoice.sdk;

import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.Objects;

/** Настройки клиента для одного API-ключа Workspace. */
public final class ClientBuilder {
    private final String apiKey;
    private URI baseUrl = Client.DEFAULT_BASE_URL;
    private Duration requestTimeout = Duration.ofSeconds(60);
    private HttpClient httpClient;

    /** Запоминает API-ключ Workspace. */
    ClientBuilder(String apiKey) {
        this.apiKey = apiKey;
    }

    /** Задаёт базовый HTTP(S)-адрес с необязательным префиксом пути. */
    public ClientBuilder baseUrl(URI baseUrl) {
        this.baseUrl = Objects.requireNonNull(baseUrl, "Укажите базовый адрес.");
        return this;
    }

    /** Задаёт время ожидания HTTP-ответа по правилам HttpRequest.timeout. */
    public ClientBuilder requestTimeout(Duration timeout) {
        this.requestTimeout = Objects.requireNonNull(timeout, "Укажите таймаут запроса.");
        return this;
    }

    /** Использует настроенный транспорт с политикой перенаправлений NEVER. */
    public ClientBuilder httpClient(HttpClient httpClient) {
        this.httpClient = Objects.requireNonNull(httpClient, "Укажите HTTP-клиент.");
        return this;
    }

    /** Создаёт клиент без сетевого запроса. */
    public Client build() {
        return new Client(transport());
    }

    /** Проверяет конфигурацию при создании транспорта. */
    Transport transport() {
        return new Transport(apiKey, baseUrl, requestTimeout, httpClient);
    }
}
