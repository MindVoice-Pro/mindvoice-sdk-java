// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

/** Необязательные параметры метода {@code listAnalysisCriterionTemplates}. */
public final class ListAnalysisCriterionTemplatesParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public ListAnalysisCriterionTemplatesParams() {}

    /** Задаёт параметр locale. Значение null убирает параметр из запроса. */
    public ListAnalysisCriterionTemplatesParams locale(String value) {
        values.query("locale", value);
        return this;
    }

    /** Задаёт параметр category. Значение null убирает параметр из запроса. */
    public ListAnalysisCriterionTemplatesParams category(String value) {
        values.query("category", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
