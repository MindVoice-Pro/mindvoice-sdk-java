// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Хранение и срок удаления для RecordingItem.
 *
 * @param uploadedAt Время загрузки в хранилище.
 * @param retentionHours Зафиксированный срок хранения, часы.
 * @param retentionExpiresAt Дата планового удаления исходника.
 * @param deletedAt Дата удаления.
 * @param deletedBy Идентификатор удалившего пользователя.
 * @param isAnnulled Запись исключена из дальнейшей работы; удаление аудио само по себе её не аннулирует.
 * @param annulledAt Дата аннулирования записи.
 * @param annulledByUserId Идентификатор пользователя, аннулировавшего запись.
 */
public record RecordingItemStorage(
        @JsonProperty("uploaded_at") String uploadedAt,
        @JsonProperty("retention_hours") Integer retentionHours,
        @JsonProperty("retention_expires_at") String retentionExpiresAt,
        @JsonProperty("deleted_at") String deletedAt,
        @JsonProperty("deleted_by") String deletedBy,
        @JsonProperty("is_annulled") Boolean isAnnulled,
        @JsonProperty("annulled_at") String annulledAt,
        @JsonProperty("annulled_by_user_id") String annulledByUserId
) {}
