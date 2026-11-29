// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TranscriptContent.
 *
 * @param language Код языка, возвращённый распознаванием.
 * @param segments Сегменты в порядке аудиозаписи.
 * @param words Слова; пустой список, если провайдер не выдаёт пословные таймкоды.
 * @param searchResults Результаты настроенного поиска фраз.
 * @param hasDiarization В сегментах или словах результата есть непустые метки дикторов, включая ID 0.
 */
public record TranscriptContent(
        @JsonProperty("language") String language,
        @JsonProperty("segments") List<TranscriptSegment> segments,
        @JsonProperty("words") List<TranscriptWord> words,
        @JsonProperty("search_results") List<TranscriptSearchResult> searchResults,
        @JsonProperty("has_diarization") Boolean hasDiarization
) {}
