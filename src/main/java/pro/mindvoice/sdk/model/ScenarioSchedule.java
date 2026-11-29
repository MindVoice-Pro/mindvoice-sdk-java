// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Типизированное сообщение ScenarioSchedule.
 *
 * @param frequency Частота. Значения: hourly, daily, weekly.
 * @param timezone Часовой пояс IANA, проверяется сервером.
 * @param time Локальное время.
 * @param weekday День недели: понедельник=0, воскресенье=6.
 */
public record ScenarioSchedule(
        @JsonProperty("frequency") String frequency,
        @JsonProperty("timezone") String timezone,
        @JsonProperty("time") String time,
        @JsonProperty("weekday") Long weekday
) {}
