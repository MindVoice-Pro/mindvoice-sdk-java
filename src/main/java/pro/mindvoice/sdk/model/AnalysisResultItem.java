// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Публичное представление результата анализа.
 *
 * @param id Идентификатор ресурса; существующие префиксы и формат сохраняются.
 * @param createdAt Дата создания.
 * @param source Источник данных
 * @param result Результат выполнения
 * @param usage Объём использования
 * @param statistics Счётчики результата анализа.
 * @param recording Полная карточка аудиофайла с метаданными; возвращается только при include_recording=true.
 */
public record AnalysisResultItem(
        @JsonProperty("id") String id,
        @JsonProperty("created_at") String createdAt,
        @JsonProperty("source") AnalysisResultItemSource source,
        @JsonProperty("result") AnalysisResultItemResult result,
        @JsonProperty("usage") AnalysisResultItemUsage usage,
        @JsonProperty("statistics") AnalysisResultItemStatistics statistics,
        @JsonProperty("recording") RecordingItem recording
) {}
