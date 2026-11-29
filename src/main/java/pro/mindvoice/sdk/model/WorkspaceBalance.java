// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение WorkspaceBalance.
 *
 * @param amount Точная сумма.
 * @param reservedAmount Зарезервированная точная сумма.
 * @param availableAmount Доступная сумма после резервирования.
 * @param currency Валюта счёта.
 */
public record WorkspaceBalance(
        @JsonProperty("amount") String amount,
        @JsonProperty("reserved_amount") String reservedAmount,
        @JsonProperty("available_amount") String availableAmount,
        @JsonProperty("currency") String currency
) {}
