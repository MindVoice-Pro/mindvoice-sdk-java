// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сведения о создании и изменении для WorkspaceItem.
 *
 * @param createdAt Дата создания.
 */
public record WorkspaceItemAudit(
        @JsonProperty("created_at") String createdAt
) {}
