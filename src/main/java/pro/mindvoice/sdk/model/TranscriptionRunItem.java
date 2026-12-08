// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Публичное представление запуска транскрибации.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param source Источник данных
 * @param execution Параметры выполнения
 * @param model Выбранная модель
 * @param billing Финансовые сведения
 * @param retry Повторы обработки
 * @param error Сведения об ошибке
 * @param result Результат выполнения
 * @param statistics Сводные показатели
 * @param resultReason Причина завершения без текста. No speech означает отсутствие обнаруженной речи.
 */
public record TranscriptionRunItem(
        @JsonProperty("id") String id,
        @JsonProperty("source") TranscriptionRunItemSource source,
        @JsonProperty("execution") TranscriptionRunItemExecution execution,
        @JsonProperty("model") TranscriptionRunItemModel model,
        @JsonProperty("billing") TranscriptionRunItemBilling billing,
        @JsonProperty("retry") TranscriptionRunItemRetry retry,
        @JsonProperty("error") TranscriptionRunItemError error,
        @JsonProperty("result") TranscriptionRunItemResult result,
        @JsonProperty("statistics") TranscriptionRunItemStatistics statistics,
        @JsonProperty("result_reason") String resultReason
) {
    /** Создаёт модель без добавленных необязательных полей. */
    public TranscriptionRunItem(String id, TranscriptionRunItemSource source, TranscriptionRunItemExecution execution, TranscriptionRunItemModel model, TranscriptionRunItemBilling billing, TranscriptionRunItemRetry retry, TranscriptionRunItemError error, TranscriptionRunItemResult result, TranscriptionRunItemStatistics statistics) {
        this(id, source, execution, model, billing, retry, error, result, statistics, null);
    }
}
