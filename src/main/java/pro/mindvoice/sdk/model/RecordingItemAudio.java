// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Параметры аудиозаписи для RecordingItem.
 *
 * @param durationSeconds Длительность, секунды.
 * @param recordedAt Время записи разговора.
 * @param technical Результат технического анализа аудио; отсутствует до готовности.
 */
public record RecordingItemAudio(
        @JsonProperty("duration_seconds") Integer durationSeconds,
        @JsonProperty("recorded_at") String recordedAt,
        @JsonProperty("technical") AudioInfo technical
) {}
