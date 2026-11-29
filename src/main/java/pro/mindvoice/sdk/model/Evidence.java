// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение Evidence.
 *
 * @param timeRange Смещения в исходном аудио, секунды.
 * @param text Подтверждающий фрагмент текста расшифровки.
 * @param speakerId Идентификатор говорящего.
 * @param absoluteTimeRange Абсолютное положение цитаты в исходном аудио.
 */
public record Evidence(
        @JsonProperty("time_range") TimeRange timeRange,
        @JsonProperty("text") String text,
        @JsonProperty("speaker_id") String speakerId,
        @JsonProperty("absolute_time_range") TimeRange absoluteTimeRange
) {}
