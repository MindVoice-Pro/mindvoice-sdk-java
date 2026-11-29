// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Описывает фильтры источника анализа в именах параметров списка транскрибаций.
 *
 * @param type Тип ресурса или настройки.
 * @param transcriptionScenarioId Идентификатор сценария распознавания.
 * @param sourceScenarioId Прежний alias сценария источника. Используйте transcription_scenario_id; одновременно задавать разные значения нельзя.
 * @param transcriptionId Прежний фильтр текста расшифровки.
 * @param jobId Идентификатор пакетного выполнения.
 * @param fileId Идентификатор исходной записи; прежний поисковый фильтр сохраняется.
 * @param search Поисковая строка.
 * @param status Состояние ресурса.
 * @param scenario Отбор по сценариям.
 * @param model Модель либо фильтр моделей согласно типу поля.
 * @param hasSummary Резюме уже сформировано.
 * @param hasDiarization Фактическое наличие непустых меток дикторов в результате транскрибации.
 * @param wordsFrom Минимум слов.
 * @param wordsTo Максимум слов.
 * @param createdFrom Нижняя граница даты создания.
 * @param createdTo Верхняя граница даты создания.
 * @param metadataFilters Условия сравнения метаданных.
 * @param metadataLogic Связь плоских условий метаданных; по умолчанию И. Значения: and, or.
 * @param metadataGroup Дерево условий И/ИЛИ; не совмещается с непустым metadata_filters.
 * @param onlyWithoutAnalysis Только транскрибации без успешного неаннулированного анализа по любому сценарию.
 */
public record AnalysisSourceFilter(
        @JsonProperty("type") String type,
        @JsonProperty("transcription_scenario_id") String transcriptionScenarioId,
        @JsonProperty("source_scenario_id") String sourceScenarioId,
        @JsonProperty("transcription_id") String transcriptionId,
        @JsonProperty("job_id") String jobId,
        @JsonProperty("file_id") String fileId,
        @JsonProperty("search") String search,
        @JsonProperty("status") List<String> status,
        @JsonProperty("scenario") List<String> scenario,
        @JsonProperty("model") List<String> model,
        @JsonProperty("has_summary") Boolean hasSummary,
        @JsonProperty("has_diarization") Boolean hasDiarization,
        @JsonProperty("words_from") Integer wordsFrom,
        @JsonProperty("words_to") Integer wordsTo,
        @JsonProperty("created_from") String createdFrom,
        @JsonProperty("created_to") String createdTo,
        @JsonProperty("metadata_filters") List<MetadataFilter> metadataFilters,
        @JsonProperty("metadata_logic") String metadataLogic,
        @JsonProperty("metadata_group") MetadataGroup metadataGroup,
        @JsonProperty("only_without_analysis") Boolean onlyWithoutAnalysis
) {}
