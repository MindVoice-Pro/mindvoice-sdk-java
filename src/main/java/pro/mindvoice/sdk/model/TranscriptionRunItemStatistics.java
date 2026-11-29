// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сводные показатели для TranscriptionRunItem.
 *
 * @param wordCount Количество слов.
 * @param charactersWithSpaces Символы с пробелами.
 * @param charactersWithoutSpaces Символы без пробелов.
 * @param analysesCount Число успешно завершённых нетестовых анализов конкретной транскрибации.
 */
public record TranscriptionRunItemStatistics(
        @JsonProperty("word_count") Integer wordCount,
        @JsonProperty("characters_with_spaces") Integer charactersWithSpaces,
        @JsonProperty("characters_without_spaces") Integer charactersWithoutSpaces,
        @JsonProperty("analyses_count") Integer analysesCount
) {}
