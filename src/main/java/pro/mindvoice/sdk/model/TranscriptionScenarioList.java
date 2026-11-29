// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Возвращает страницу сценариев транскрибации с общим количеством.
 *
 * @param scenarios Типизированная коллекция результатов соответствующего домена.
 * @param pagination Метаданные страницы.
 */
public record TranscriptionScenarioList(
        @JsonProperty("scenarios") List<TranscriptionScenarioItem> scenarios,
        @JsonProperty("pagination") Pagination pagination
) {}
