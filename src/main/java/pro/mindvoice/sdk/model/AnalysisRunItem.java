// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Публичное представление запуска анализа.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param source Источник данных
 * @param execution Параметры выполнения
 * @param retry Повторы обработки
 * @param model Выбранная модель
 * @param billing Финансовые сведения
 * @param error Сведения об ошибке
 */
public record AnalysisRunItem(
        @JsonProperty("id") String id,
        @JsonProperty("source") AnalysisRunItemSource source,
        @JsonProperty("execution") AnalysisRunItemExecution execution,
        @JsonProperty("retry") AnalysisRunItemRetry retry,
        @JsonProperty("model") AnalysisRunItemModel model,
        @JsonProperty("billing") AnalysisRunItemBilling billing,
        @JsonProperty("error") AnalysisRunItemError error
) {}
