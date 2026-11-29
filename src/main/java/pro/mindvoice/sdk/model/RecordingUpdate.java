// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Запрос изменения пользовательских полей аудиозаписи.
 *
 * @param updateMask Обязательная маска изменяемых полей через запятую, пути в lowerCamelCase как в ProtoJSON FieldMask. В JSON payload имена snake_case. Поле в маске без значения сбрасывает optional-поле; для repeated/map в маске отсутствие значения означает []/{}. Обязательные поля сбрасывать нельзя.
 * @param metadata Ключи верхнего уровня metadata: от 1 до 64 символов, только строчные a-z, цифры 0-9 и _. Проверяется полная исходная строка без нормализации; цифра и _ допустимы в начале. Значения и ключи вложенных объектов этим правилом не ограничены. Прежний неподходящий ключ можно удалить или передать с неизменным JSON-значением; изменение его значения и добавление новых неподходящих ключей возвращают 422. Чтение и фильтрация прежних ключей сохраняются.
 * @param file Свойства файла
 * @param audio Параметры аудиозаписи
 */
public record RecordingUpdate(
        @JsonProperty("update_mask") String updateMask,
        @JsonProperty("metadata") Map<String, JsonNode> metadata,
        @JsonProperty("file") RecordingUpdateFile file,
        @JsonProperty("audio") RecordingUpdateAudio audio
) {
    /** Создаёт запрос без необязательных полей. */
    public RecordingUpdate(String updateMask) {
        this(updateMask, null, null, null);
    }
}
