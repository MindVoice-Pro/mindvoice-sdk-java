// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение TranscriptWord.
 *
 * @param text Слово с пунктуацией, если её возвращает провайдер.
 * @param timeRange Смещения в исходном аудио, секунды.
 * @param absoluteTimeRange Абсолютные смещения в исходном аудио после нарезки на части.
 * @param speakerId Идентификатор говорящего, без предположения о его личности.
 * @param confidence Оценка уверенности провайдера; отсутствие не равно нулю.
 */
public record TranscriptWord(
        @JsonProperty("text") String text,
        @JsonProperty("time_range") TimeRange timeRange,
        @JsonProperty("absolute_time_range") TimeRange absoluteTimeRange,
        @JsonProperty("speaker_id") String speakerId,
        @JsonProperty("confidence") BigDecimal confidence
) {}
