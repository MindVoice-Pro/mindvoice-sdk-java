// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение AnalysisAnswer.
 *
 * @param value Типизированное значение.
 * @param evidence Подтверждающие цитаты.
 * @param criterion Снимок критерия из запуска.
 * @param confidence Уверенность модели.
 * @param explanation Объяснение ответа.
 * @param isCritical Отклонение по правилу исторического критерия; вычисляется сервером.
 */
public record AnalysisAnswer(
        @JsonProperty("value") AnswerValue value,
        @JsonProperty("evidence") List<Evidence> evidence,
        @JsonProperty("criterion") AnswerCriterion criterion,
        @JsonProperty("confidence") BigDecimal confidence,
        @JsonProperty("explanation") String explanation,
        @JsonProperty("is_critical") Boolean isCritical
) {}
