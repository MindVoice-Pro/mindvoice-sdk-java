// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Тариф и период текущего обзора Workspace.
 *
 * @param name Название текущего тарифа.
 * @param isPublic Публичный тариф.
 * @param periodStart Начальная дата текущего периода.
 * @param periodEnd Текущая дата периода по Москве.
 * @param retentionDays Срок хранения, дни.
 * @param retentionHours Срок хранения, часы.
 */
public record WorkspaceOverviewPlan(
        @JsonProperty("name") String name,
        @JsonProperty("is_public") Boolean isPublic,
        @JsonProperty("period_start") String periodStart,
        @JsonProperty("period_end") String periodEnd,
        @JsonProperty("retention_days") Long retentionDays,
        @JsonProperty("retention_hours") Long retentionHours
) {}
