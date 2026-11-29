// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сводные показатели для TranscriptionScenarioItem.
 *
 * @param runs Число запусков.
 * @param successRuns Успешные запуски.
 * @param failedRuns Число неуспешных запусков.
 * @param lastRunAt Последний запуск.
 */
public record TranscriptionScenarioItemStatistics(
        @JsonProperty("runs") Integer runs,
        @JsonProperty("success_runs") Integer successRuns,
        @JsonProperty("failed_runs") Integer failedRuns,
        @JsonProperty("last_run_at") String lastRunAt
) {}
