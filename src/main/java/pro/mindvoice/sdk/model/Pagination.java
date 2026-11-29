// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Метаданные страницы. Возможности пагинации конкретного пути не расширяются автоматически.
 *
 * @param pageSize Запрошенный размер страницы; 0 только там, где текущий API разрешает его.
 * @param offset Смещение страницы в отфильтрованной выборке.
 * @param totalCount Количество всей отфильтрованной выборки, а не страницы; целое число uint32.
 */
public record Pagination(
        @JsonProperty("page_size") Integer pageSize,
        @JsonProperty("offset") Integer offset,
        @JsonProperty("total_count") Long totalCount
) {}
