// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Результат выполнения для TranscriptionRunItem.
 *
 * @param summaryStatus Состояние генерации резюме.
 * @param hasSummary Резюме уже сформировано.
 * @param hasDiarization В сегментах или словах результата есть непустые метки дикторов, включая ID 0.
 * @param isAnnulled Транскрибация необратимо аннулирована, включая неудачный запуск без текста.
 */
public record TranscriptionRunItemResult(
        @JsonProperty("summary_status") String summaryStatus,
        @JsonProperty("has_summary") Boolean hasSummary,
        @JsonProperty("has_diarization") Boolean hasDiarization,
        @JsonProperty("is_annulled") Boolean isAnnulled
) {}
