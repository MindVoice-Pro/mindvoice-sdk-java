// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Список workspace текущего пользователя.
 *
 * @param workspaces Типизированная коллекция результатов соответствующего домена.
 */
public record WorkspaceList(
        @JsonProperty("workspaces") List<WorkspaceItem> workspaces
) {}
