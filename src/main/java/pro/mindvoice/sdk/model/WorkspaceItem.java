// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO workspace в списке доступных контуров.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param name Название.
 * @param access Права и доступность
 * @param audit Сведения о создании и изменении
 * @param description Описание.
 * @param subscriberId Идентификатор финансовой организации (абонента).
 */
public record WorkspaceItem(
        @JsonProperty("id") String id,
        @JsonProperty("name") String name,
        @JsonProperty("access") WorkspaceItemAccess access,
        @JsonProperty("audit") WorkspaceItemAudit audit,
        @JsonProperty("description") String description,
        @JsonProperty("subscriber_id") String subscriberId
) {}
