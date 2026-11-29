// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

/** Необязательные параметры метода {@code getRecordingAnalysisResult}. */
public final class GetRecordingAnalysisResultParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public GetRecordingAnalysisResultParams() {}

    /** Включить полную карточку аудиофайла с метаданными. Значение null убирает параметр из запроса. */
    public GetRecordingAnalysisResultParams includeRecording(Boolean value) {
        values.query("include_recording", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
