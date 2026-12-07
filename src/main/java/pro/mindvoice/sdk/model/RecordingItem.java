// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Аудиозапись: файл, аудиодиагностика, хранение, обработка, импорт и статистика.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param source Источник записи. Scenario обозначает импорт по сценарию хранилища.
 * @param metadata Пользовательские либо доменные метаданные; известный системный контракт не скрывается здесь.
 * @param file Свойства файла
 * @param storage Хранение и срок удаления
 * @param processing Состояние обработки
 * @param statistics Сводные показатели
 * @param description Описание записи. Максимум 1 048 576 байт в UTF-8.
 * @param audio Параметры аудиозаписи
 * @param importState Состояние импорта
 */
public record RecordingItem(
        @JsonProperty("id") String id,
        @JsonProperty("source") String source,
        @JsonProperty("metadata") Map<String, JsonNode> metadata,
        @JsonProperty("file") RecordingItemFile file,
        @JsonProperty("storage") RecordingItemStorage storage,
        @JsonProperty("processing") RecordingItemProcessing processing,
        @JsonProperty("statistics") RecordingItemStatistics statistics,
        @JsonProperty("description") String description,
        @JsonProperty("audio") RecordingItemAudio audio,
        @JsonProperty("import_state") RecordingItemImportState importState
) {
    /** Создаёт модель без добавленных необязательных полей. */
    public RecordingItem(String id, String source, Map<String, JsonNode> metadata, RecordingItemFile file, RecordingItemStorage storage, RecordingItemProcessing processing, RecordingItemStatistics statistics, RecordingItemAudio audio, RecordingItemImportState importState) {
        this(id, source, metadata, file, storage, processing, statistics, null, audio, importState);
    }
}
