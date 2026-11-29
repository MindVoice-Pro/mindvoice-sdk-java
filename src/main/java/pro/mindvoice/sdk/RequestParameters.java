package pro.mindvoice.sdk;

import java.io.IOException;
import java.net.http.HttpRequest;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;

/** Хранит параметры операции и кодирует HTTP-запрос по правилам OpenAPI. */
final class RequestParameters {
    private final Map<String, QueryValue> query = new LinkedHashMap<>();
    private final Map<String, String> headers = new LinkedHashMap<>();

    /** Отмечает query-параметр, передаваемый одним JSON-значением. */
    private record QueryValue(Object value, boolean json) {}

    /** Сохраняет обычный параметр строки запроса. */
    void query(String name, Object value) {
        query.put(name, new QueryValue(value, false));
    }

    /** Сохраняет параметр, который API ожидает в виде JSON. */
    void json(String name, Object value) {
        query.put(name, new QueryValue(value, true));
    }

    /** Сохраняет необязательный заголовок операции. */
    void header(String name, String value) {
        headers.put(name, value);
    }

    /** Добавляет переданные HTTP-заголовки операции. */
    void applyHeaders(HttpRequest.Builder request) {
        headers.forEach((name, value) -> {
            if (value != null) {
                request.header(name, value);
            }
        });
    }

    /** Формирует строку запроса с экранированными именами и значениями. */
    String queryString() throws IOException {
        var parts = new StringJoiner("&");
        for (var entry : query.entrySet()) {
            String name = Transport.encode(entry.getKey());
            QueryValue parameter = entry.getValue();
            Object value = parameter.value();

            // Массивы form/explode используют повторяющиеся ключи, JSON-фильтр — один ключ.
            if (value == null) {
                continue;
            }
            if (parameter.json()) {
                parts.add(name + "=" + Transport.encode(Transport.JSON.writeValueAsString(value)));
            } else if (value instanceof Iterable<?> items) {
                for (Object item : items) {
                    if (item == null) {
                        throw new IllegalArgumentException("Элементы параметра " + entry.getKey() + " не могут быть null.");
                    }
                    parts.add(name + "=" + Transport.encode(item.toString()));
                }
            } else {
                parts.add(name + "=" + Transport.encode(value.toString()));
            }
        }
        return parts.toString();
    }
}
