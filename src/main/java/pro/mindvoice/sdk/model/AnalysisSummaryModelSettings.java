// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Параметры сэмплирования сводки AI-анализа.
 *
 * @param temperature Температура сводки, по умолчанию 0.3 для новой формы.
 * @param topP Top P сводки, по умолчанию 0.8 для новой формы.
 */
public record AnalysisSummaryModelSettings(
        @JsonProperty("temperature") BigDecimal temperature,
        @JsonProperty("top_p") BigDecimal topP
) {}
