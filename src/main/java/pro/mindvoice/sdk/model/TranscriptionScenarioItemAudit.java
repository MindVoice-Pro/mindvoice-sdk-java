// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сведения о создании и изменении для TranscriptionScenarioItem.
 *
 * @param createdAt Дата создания.
 * @param updatedAt Дата последнего изменения.
 * @param createdBy Автор создания.
 * @param clonedFromId Исходный сценарий клонирования.
 */
public record TranscriptionScenarioItemAudit(
        @JsonProperty("created_at") String createdAt,
        @JsonProperty("updated_at") String updatedAt,
        @JsonProperty("created_by") String createdBy,
        @JsonProperty("cloned_from_id") String clonedFromId
) {}
