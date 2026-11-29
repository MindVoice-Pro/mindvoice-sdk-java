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
        @JsonProperty("statistics") TranscriptionRunItemStatistics statistics
) {}
