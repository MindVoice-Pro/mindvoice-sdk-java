// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Сохранённая стоимость транскрибации до скидок.
 *
 * @param cost Полная сохранённая стоимость STT в рублях до скидок и грантов, без отдельного LLM-резюме.
 */
public record TranscriptionRunItemBilling(
        @JsonProperty("cost") String cost
) {}
