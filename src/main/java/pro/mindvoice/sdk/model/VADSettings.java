// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Настройки поиска речи и сокращения пауз перед транскрибацией.
 *
 * @param threshold Вероятность, с которой Silero отмечает начало речи.
 * @param negThreshold Порог окончания речи. Null вычисляет его автоматически из threshold.
 * @param samplingRate Частота анализа в герцах. Значения: 8000, 16000.
 * @param minSpeechDurationMs Минимальная длительность речевого участка в миллисекундах.
 * @param minSilenceDurationMs Длительность паузы для завершения речевого участка в миллисекундах.
 * @param speechPadMs Запас аудио с каждой стороны речи в миллисекундах.
 * @param maxSpeechDurationS Предельная длительность речевого участка в секундах. Null снимает ограничение.
 * @param minSilenceAtMaxSpeech Минимальная пауза для разбиения длинного участка в миллисекундах.
 * @param useMaxPossSilAtMaxSpeech Выбирать самую длинную подходящую паузу при разбиении.
 * @param minTrimGapMs Минимальная длина вырезаемого промежутка в миллисекундах.
 */
public record VADSettings(
        @JsonProperty("threshold") BigDecimal threshold,
        @JsonProperty("neg_threshold") BigDecimal negThreshold,
        @JsonProperty("sampling_rate") Long samplingRate,
        @JsonProperty("min_speech_duration_ms") Long minSpeechDurationMs,
        @JsonProperty("min_silence_duration_ms") Long minSilenceDurationMs,
        @JsonProperty("speech_pad_ms") Long speechPadMs,
        @JsonProperty("max_speech_duration_s") BigDecimal maxSpeechDurationS,
        @JsonProperty("min_silence_at_max_speech") Long minSilenceAtMaxSpeech,
        @JsonProperty("use_max_poss_sil_at_max_speech") Boolean useMaxPossSilAtMaxSpeech,
        @JsonProperty("min_trim_gap_ms") Long minTrimGapMs
) {}
