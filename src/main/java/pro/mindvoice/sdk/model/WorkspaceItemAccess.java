// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Права и доступность для WorkspaceItem.
 *
 * @param role Роль участника в указанном контексте.
 * @param isDefault Ресурс выбран по умолчанию.
 * @param canViewFinances Разрешён просмотр финансов.
 */
public record WorkspaceItemAccess(
        @JsonProperty("role") String role,
        @JsonProperty("is_default") Boolean isDefault,
        @JsonProperty("can_view_finances") Boolean canViewFinances
) {}
