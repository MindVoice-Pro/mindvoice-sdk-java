// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Возвращает страницу пакетных исполнений сценария.
 *
 * @param executions Типизированная коллекция результатов соответствующего домена.
 * @param pagination Метаданные страницы.
 */
public record AnalysisScenarioExecutionList(
        @JsonProperty("executions") List<AnalysisScenarioExecutionItem> executions,
        @JsonProperty("pagination") Pagination pagination
) {}
