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
 * @param avatarUrl Версионный путь к аватару рабочего пространства с проверкой доступа.
 * @param subscriberId Идентификатор финансовой организации (абонента).
 */
public record WorkspaceItem(
        @JsonProperty("id") String id,
        @JsonProperty("name") String name,
        @JsonProperty("access") WorkspaceItemAccess access,
        @JsonProperty("audit") WorkspaceItemAudit audit,
        @JsonProperty("description") String description,
        @JsonProperty("avatar_url") String avatarUrl,
        @JsonProperty("subscriber_id") String subscriberId
) {
    /** Создаёт модель без добавленных необязательных полей. */
    public WorkspaceItem(String id, String name, WorkspaceItemAccess access, WorkspaceItemAudit audit, String description, String subscriberId) {
        this(id, name, access, audit, description, null, subscriberId);
    }
}
