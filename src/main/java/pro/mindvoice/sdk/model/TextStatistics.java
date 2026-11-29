// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TextStatistics.
 *
 * @param wordCount Количество слов.
 * @param charactersWithSpaces Количество символов с пробелами.
 * @param charactersWithoutSpaces Количество символов без пробелов.
 */
public record TextStatistics(
        @JsonProperty("word_count") Integer wordCount,
        @JsonProperty("characters_with_spaces") Integer charactersWithSpaces,
        @JsonProperty("characters_without_spaces") Integer charactersWithoutSpaces
) {}
