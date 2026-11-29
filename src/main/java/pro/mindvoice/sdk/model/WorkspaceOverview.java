// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Агрегированный обзор workspace.
 *
 * @param workspaceId Идентификатор Workspace; обязательна проверка доступа.
 * @param status Состояние ресурса.
 * @param billing Финансовые сведения
 * @param statistics Сводные показатели
 */
public record WorkspaceOverview(
        @JsonProperty("workspace_id") String workspaceId,
        @JsonProperty("status") String status,
        @JsonProperty("billing") WorkspaceOverviewBilling billing,
        @JsonProperty("statistics") WorkspaceOverviewStatistics statistics
) {}
