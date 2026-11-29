// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AudioInfo.
 *
 * @param containerFormat Контейнер, например MP3.
 * @param codec Кодек.
 * @param bitrateKbps Битрейт, килобиты в секунду.
 * @param bitrateMode Режим битрейта.
 * @param sampleRateHz Частота дискретизации, Гц.
 * @param channels Количество каналов.
 * @param channelLayout Расположение каналов.
 * @param bitDepth Битовая глубина.
 * @param encoder Имя кодировщика.
 * @param originalCreatedAt Исходный текст даты из тегов; может не быть RFC 3339.
 * @param durationSeconds Точная длительность из аудиодиагностики, секунды.
 * @param quality Диагностика качества аудио.
 * @param tags Произвольные строковые теги аудиофайла.
 * @param sampleFormat Формат отсчётов: целочисленный или с плавающей точкой. Значения: integer, float.
 */
public record AudioInfo(
        @JsonProperty("container_format") String containerFormat,
        @JsonProperty("codec") String codec,
        @JsonProperty("bitrate_kbps") Integer bitrateKbps,
        @JsonProperty("bitrate_mode") String bitrateMode,
        @JsonProperty("sample_rate_hz") Integer sampleRateHz,
        @JsonProperty("channels") Integer channels,
        @JsonProperty("channel_layout") String channelLayout,
        @JsonProperty("bit_depth") Integer bitDepth,
        @JsonProperty("encoder") String encoder,
        @JsonProperty("original_created_at") String originalCreatedAt,
        @JsonProperty("duration_seconds") BigDecimal durationSeconds,
        @JsonProperty("quality") AudioQuality quality,
        @JsonProperty("tags") Map<String, String> tags,
        @JsonProperty("sample_format") String sampleFormat
) {}
