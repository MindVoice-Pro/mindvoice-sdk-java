// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Результат одного поискового запроса в аудиоканале, включая отсутствие совпадений.
 *
 * @param query Поисковая строка.
 * @param channel Канал аудио или realtime-подписки; конкретный тип определяется схемой.
 * @param hits Совпадения поискового запроса.
 */
public record TranscriptSearchResult(
        @JsonProperty("query") String query,
        @JsonProperty("channel") Integer channel,
        @JsonProperty("hits") List<TranscriptSearchHit> hits
) {}
