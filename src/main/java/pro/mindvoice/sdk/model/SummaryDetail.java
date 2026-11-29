// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение SummaryDetail.
 *
 * @param overview Обзор разговора.
 * @param topics Темы разговора.
 * @param keyEvents Ключевые события; исходное поле keyEvents.
 * @param problems Обнаруженные проблемы.
 */
public record SummaryDetail(
        @JsonProperty("overview") String overview,
        @JsonProperty("topics") List<String> topics,
        @JsonProperty("key_events") List<String> keyEvents,
        @JsonProperty("problems") List<String> problems
) {}
