// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Запрос асинхронного скачивания аудиофайла по прямой ссылке.
 *
 * @param file Свойства файла
 * @param description Описание записи. Максимум 1 048 576 байт в UTF-8.
 * @param metadata Ключи верхнего уровня metadata: от 1 до 64 символов, только строчные a-z, цифры 0-9 и _. Проверяется полная исходная строка без нормализации; цифра и _ допустимы в начале. Значения и ключи вложенных объектов этим правилом не ограничены. Неподходящий ключ возвращает 422 до сохранения и постановки задачи.
 * @param storage Хранение и срок удаления
 * @param audio Фактическое время записи.
 * @param checkDuplicates Проверять SHA-256 среди неудалённых исходников текущего Workspace. false разрешает повторную загрузку.
 */
public record RecordingImport(
        @JsonProperty("file") RecordingImportFile file,
        @JsonProperty("description") String description,
        @JsonProperty("metadata") Map<String, JsonNode> metadata,
        @JsonProperty("storage") RecordingImportStorage storage,
        @JsonProperty("audio") RecordingImportAudio audio,
        @JsonProperty("check_duplicates") Boolean checkDuplicates
) {
    /** Создаёт модель без добавленных необязательных полей. */
    public RecordingImport(RecordingImportFile file, Map<String, JsonNode> metadata, RecordingImportStorage storage, RecordingImportAudio audio, Boolean checkDuplicates) {
        this(file, null, metadata, storage, audio, checkDuplicates);
    }

    /** Создаёт запрос без необязательных полей. */
    public RecordingImport(RecordingImportFile file) {
        this(file, null, null, null, null, null);
    }
}
