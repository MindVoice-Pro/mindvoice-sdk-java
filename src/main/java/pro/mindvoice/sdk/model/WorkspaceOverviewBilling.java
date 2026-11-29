// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Финансовые сведения для WorkspaceOverview.
 *
 * @param balance Точный баланс счёта.
 * @param plan поле plan
 * @param currentPeriodCost Точные расходы текущего периода.
 */
public record WorkspaceOverviewBilling(
        @JsonProperty("balance") WorkspaceBalance balance,
        @JsonProperty("plan") WorkspaceOverviewPlan plan,
        @JsonProperty("current_period_cost") String currentPeriodCost
) {}
