// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

import java.util.List;

/** Необязательные параметры метода {@code listAnalysisScenarioExecutions}. */
public final class ListAnalysisScenarioExecutionsParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public ListAnalysisScenarioExecutionsParams() {}

    /** Задаёт параметр page_size. Значение null убирает параметр из запроса. */
    public ListAnalysisScenarioExecutionsParams pageSize(Integer value) {
        values.query("page_size", value);
        return this;
    }

    /** Задаёт параметр offset. Значение null убирает параметр из запроса. */
    public ListAnalysisScenarioExecutionsParams offset(Integer value) {
        values.query("offset", value);
        return this;
    }

    /** Задаёт параметр status. Значение null убирает параметр из запроса. */
    public ListAnalysisScenarioExecutionsParams status(List<String> value) {
        values.query("status", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
