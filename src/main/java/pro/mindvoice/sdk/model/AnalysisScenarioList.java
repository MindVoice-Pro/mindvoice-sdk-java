// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Возвращает серверную страницу сценариев и размер полной выборки.
 *
 * @param scenarios Типизированная коллекция результатов соответствующего домена.
 * @param pagination Метаданные страницы.
 */
public record AnalysisScenarioList(
        @JsonProperty("scenarios") List<AnalysisScenarioItem> scenarios,
        @JsonProperty("pagination") Pagination pagination
) {}
