// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Полная карточка анализа с неизменным ID запуска и необязательным результатом.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param source Источник данных
 * @param execution Параметры выполнения
 * @param retry Повторы обработки
 * @param model Выбранная модель
 * @param billing Финансовые сведения
 * @param result Результат выполнения
 * @param statistics Сводные показатели
 * @param error Сведения об ошибке
 */
public record AnalysisRunDetail(
        @JsonProperty("id") String id,
        @JsonProperty("source") AnalysisRunDetailSource source,
        @JsonProperty("execution") AnalysisRunDetailExecution execution,
        @JsonProperty("retry") AnalysisRunDetailRetry retry,
        @JsonProperty("model") AnalysisRunDetailModel model,
        @JsonProperty("billing") AnalysisRunDetailBilling billing,
        @JsonProperty("result") AnalysisRunDetailResult result,
        @JsonProperty("statistics") AnalysisRunDetailStatistics statistics,
        @JsonProperty("error") AnalysisRunDetailError error
) {}
