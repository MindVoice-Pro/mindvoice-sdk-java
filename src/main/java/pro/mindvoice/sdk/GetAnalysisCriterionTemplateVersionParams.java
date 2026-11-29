// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

/** Необязательные параметры метода {@code getAnalysisCriterionTemplateVersion}. */
public final class GetAnalysisCriterionTemplateVersionParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public GetAnalysisCriterionTemplateVersionParams() {}

    /** Задаёт параметр locale. Значение null убирает параметр из запроса. */
    public GetAnalysisCriterionTemplateVersionParams locale(String value) {
        values.query("locale", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
