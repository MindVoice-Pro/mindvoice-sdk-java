// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

import java.util.List;

/** Необязательные параметры метода {@code listTranscriptionScenarios}. */
public final class ListTranscriptionScenariosParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public ListTranscriptionScenariosParams() {}

    /** Задаёт параметр page_size. Значение null убирает параметр из запроса. */
    public ListTranscriptionScenariosParams pageSize(Integer value) {
        values.query("page_size", value);
        return this;
    }

    /** Задаёт параметр offset. Значение null убирает параметр из запроса. */
    public ListTranscriptionScenariosParams offset(Integer value) {
        values.query("offset", value);
        return this;
    }

    /** Задаёт параметр search. Значение null убирает параметр из запроса. */
    public ListTranscriptionScenariosParams search(String value) {
        values.query("search", value);
        return this;
    }

    /** Задаёт параметр status. Значение null убирает параметр из запроса. */
    public ListTranscriptionScenariosParams status(List<String> value) {
        values.query("status", value);
        return this;
    }

    /** Задаёт параметр model. Значение null убирает параметр из запроса. */
    public ListTranscriptionScenariosParams model(List<String> value) {
        values.query("model", value);
        return this;
    }

    /** Задаёт параметр trigger_type. Значение null убирает параметр из запроса. */
    public ListTranscriptionScenariosParams triggerType(List<String> value) {
        values.query("trigger_type", value);
        return this;
    }

    /** Задаёт параметр sort_by. Значение null убирает параметр из запроса. */
    public ListTranscriptionScenariosParams sortBy(String value) {
        values.query("sort_by", value);
        return this;
    }

    /** Задаёт параметр sort_direction. Значение null убирает параметр из запроса. */
    public ListTranscriptionScenariosParams sortDirection(String value) {
        values.query("sort_direction", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
