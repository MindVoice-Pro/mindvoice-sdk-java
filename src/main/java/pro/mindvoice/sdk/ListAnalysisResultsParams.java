// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

/** Необязательные параметры метода {@code listAnalysisResults}. */
public final class ListAnalysisResultsParams {
    private final RequestParameters values = new RequestParameters();

    /** Создаёт пустой набор параметров операции. */
    public ListAnalysisResultsParams() {}

    /** Задаёт параметр recording_id. Значение null убирает параметр из запроса. */
    public ListAnalysisResultsParams recordingId(String value) {
        values.query("recording_id", value);
        return this;
    }

    /** not_annulled — только неаннулированные (по умолчанию); annulled — только аннулированные; all — все результаты. Значения: not_annulled, annulled, all. Значение null убирает параметр из запроса. */
    public ListAnalysisResultsParams annulmentStatus(String value) {
        values.query("annulment_status", value);
        return this;
    }

    /** Задаёт параметр transcription_run_id. Значение null убирает параметр из запроса. */
    public ListAnalysisResultsParams transcriptionRunId(String value) {
        values.query("transcription_run_id", value);
        return this;
    }

    /** Фильтр по идентификатору сценария анализа. Значение null убирает параметр из запроса. */
    public ListAnalysisResultsParams analysisScenarioId(String value) {
        values.query("analysis_scenario_id", value);
        return this;
    }

    /** Включить полную карточку аудиофайла с метаданными. Значение null убирает параметр из запроса. */
    public ListAnalysisResultsParams includeRecording(Boolean value) {
        values.query("include_recording", value);
        return this;
    }

    /** Задаёт параметр page_size. Значение null убирает параметр из запроса. */
    public ListAnalysisResultsParams pageSize(Integer value) {
        values.query("page_size", value);
        return this;
    }

    /** Задаёт параметр offset. Значение null убирает параметр из запроса. */
    public ListAnalysisResultsParams offset(Integer value) {
        values.query("offset", value);
        return this;
    }

    /** Возвращает параметры для формирования HTTP-запроса. */
    RequestParameters values() {
        return values;
    }
}
