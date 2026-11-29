// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AudioQuality.
 *
 * @param silenceSeconds Суммарная тишина, секунды.
 * @param peakDbfs Пиковый уровень dBFS.
 * @param hasClipping Есть цифровой клиппинг.
 * @param clippedSamplesRatio Доля клиппированных отсчётов от 0 до 1.
 * @param averageLoudnessLufs Средняя громкость LUFS.
 * @param warning Предупреждение о качестве.
 */
public record AudioQuality(
        @JsonProperty("silence_seconds") BigDecimal silenceSeconds,
        @JsonProperty("peak_dbfs") BigDecimal peakDbfs,
        @JsonProperty("has_clipping") Boolean hasClipping,
        @JsonProperty("clipped_samples_ratio") BigDecimal clippedSamplesRatio,
        @JsonProperty("average_loudness_lufs") BigDecimal averageLoudnessLufs,
        @JsonProperty("warning") String warning
) {}
