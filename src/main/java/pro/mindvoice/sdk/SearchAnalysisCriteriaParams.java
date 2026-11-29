// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

/** Необязательные параметры метода {@code searchAnalysisCriteria}. */
public final class SearchAnalysisCriteriaParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public SearchAnalysisCriteriaParams() {}

    /** Задаёт параметр q. Значение null убирает параметр из запроса. */
    public SearchAnalysisCriteriaParams q(String value) {
        values.query("q", value);
        return this;
    }

    /** Задаёт параметр page_size. Значение null убирает параметр из запроса. */
    public SearchAnalysisCriteriaParams pageSize(Long value) {
        values.query("page_size", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
