// Сгенерировано tools/generate.py. Правки вносите в генератор или OpenAPI.
package pro.mindvoice.sdk;

import static pro.mindvoice.sdk.Transport.segment;

import java.io.IOException;
import java.net.URI;
import java.util.Objects;

import pro.mindvoice.sdk.model.ActivationRequest;
import pro.mindvoice.sdk.model.AnalysisCriterionSearchResponse;
import pro.mindvoice.sdk.model.AnalysisResultItemResponse;
import pro.mindvoice.sdk.model.AnalysisResultList;
import pro.mindvoice.sdk.model.AnalysisRunCreate;
import pro.mindvoice.sdk.model.AnalysisRunDetailResponse;
import pro.mindvoice.sdk.model.AnalysisRunItemResponse;
import pro.mindvoice.sdk.model.AnalysisRunList;
import pro.mindvoice.sdk.model.AnalysisScenarioExecutionCreate;
import pro.mindvoice.sdk.model.AnalysisScenarioExecutionItemResponse;
import pro.mindvoice.sdk.model.AnalysisScenarioExecutionList;
import pro.mindvoice.sdk.model.AnalysisScenarioItemResponse;
import pro.mindvoice.sdk.model.AnalysisScenarioList;
import pro.mindvoice.sdk.model.AnalysisTemplateItemResponse;
import pro.mindvoice.sdk.model.AnalysisTemplateList;
import pro.mindvoice.sdk.model.RecordingImport;
import pro.mindvoice.sdk.model.RecordingImportRetry;
import pro.mindvoice.sdk.model.RecordingItemResponse;
import pro.mindvoice.sdk.model.RecordingList;
import pro.mindvoice.sdk.model.RecordingUpdate;
import pro.mindvoice.sdk.model.TranscriptItemResponse;
import pro.mindvoice.sdk.model.TranscriptionRunCreate;
import pro.mindvoice.sdk.model.TranscriptionRunItemResponse;
import pro.mindvoice.sdk.model.TranscriptionRunList;
import pro.mindvoice.sdk.model.TranscriptionScenarioExecutionCreate;
import pro.mindvoice.sdk.model.TranscriptionScenarioExecutionItemResponse;
import pro.mindvoice.sdk.model.TranscriptionScenarioExecutionList;
import pro.mindvoice.sdk.model.TranscriptionScenarioItemResponse;
import pro.mindvoice.sdk.model.TranscriptionScenarioList;
import pro.mindvoice.sdk.model.WorkspaceList;
import pro.mindvoice.sdk.model.WorkspaceOverview;

/** Типизированный клиент публичного API MindVoice с API-ключом Workspace. */
public final class Client {
    /** Адрес публичного API MindVoice. */
    public static final URI DEFAULT_BASE_URL = URI.create("https://api.mindvoice.pro");

    private final Transport transport;

    /** Создаёт клиент с настройками по умолчанию. */
    public Client(String apiKey) {
        this(builder(apiKey).transport());
    }

    /** Принимает транспорт с проверенной конфигурацией. */
    Client(Transport transport) {
        this.transport = transport;
    }

    /** Создаёт настройки клиента для API-ключа Workspace. */
    public static ClientBuilder builder(String apiKey) {
        return new ClientBuilder(apiKey);
    }

    /** Возвращает пространства, доступные ключу Workspace. */
    public WorkspaceList listWorkspaces() throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces");
        return transport.json("GET", path, null, null, WorkspaceList.class);
    }

    /** Возвращает общие сведения о пространстве. */
    public WorkspaceOverview getWorkspaceOverview(String workspaceId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "overview");
        return transport.json("GET", path, null, null, WorkspaceOverview.class);
    }

    /** Загружает аудиофайл в пространство. */
    public RecordingItemResponse uploadRecording(String workspaceId, UploadRecordingInput input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.upload(path, input);
    }

    /** Возвращает страницу аудиозаписей. Использует параметры сервера по умолчанию. */
    public RecordingList listRecordings(String workspaceId) throws IOException, InterruptedException {
        return listRecordings(workspaceId, null);
    }

    /** Возвращает страницу аудиозаписей. */
    public RecordingList listRecordings(String workspaceId, ListRecordingsParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings");
        return transport.json("GET", path, params == null ? null : params.values(), null, RecordingList.class);
    }

    /** Ставит импорт аудиозаписи по внешней ссылке в очередь. */
    public RecordingItemResponse importRecording(String workspaceId, RecordingImport input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", "import");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("POST", path, null, input, RecordingItemResponse.class);
    }

    /** Ставит повторную попытку импорта аудиозаписи в очередь. */
    public RecordingItemResponse retryRecordingImport(String workspaceId, String recordingId, RecordingImportRetry input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId), "import", "retry");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("POST", path, null, input, RecordingItemResponse.class);
    }

    /** Возвращает аудиозапись по идентификатору. */
    public RecordingItemResponse getRecording(String workspaceId, String recordingId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId));
        return transport.json("GET", path, null, null, RecordingItemResponse.class);
    }

    /** Изменяет пользовательские поля аудиозаписи по маске. */
    public RecordingItemResponse updateRecording(String workspaceId, String recordingId, RecordingUpdate input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId));
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("PATCH", path, null, input, RecordingItemResponse.class);
    }

    /** Удаляет аудиозапись. */
    public RecordingItemResponse deleteRecording(String workspaceId, String recordingId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId));
        return transport.json("DELETE", path, null, null, RecordingItemResponse.class);
    }

    /** Аннулирует аудиозапись. */
    public RecordingItemResponse annulRecording(String workspaceId, String recordingId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId), "annul");
        return transport.json("POST", path, null, null, RecordingItemResponse.class);
    }

    /** Возвращает поток исходного аудио. Закройте возвращённый файл после чтения. Использует параметры сервера по умолчанию. */
    public FileResponse downloadRecording(String workspaceId, String recordingId) throws IOException, InterruptedException {
        return downloadRecording(workspaceId, recordingId, null);
    }

    /** Возвращает поток исходного аудио. Закройте возвращённый файл после чтения. */
    public FileResponse downloadRecording(String workspaceId, String recordingId, DownloadRecordingParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId), "download");
        return transport.file(path, params == null ? null : params.values());
    }

    /** Ставит повторный технический анализ аудиофайла в очередь. */
    public RecordingItemResponse retryRecordingAudioAnalysis(String workspaceId, String recordingId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId), "audio-analysis", "retry");
        return transport.json("POST", path, null, null, RecordingItemResponse.class);
    }

    /** Возвращает страницу сценариев транскрибации. Использует параметры сервера по умолчанию. */
    public TranscriptionScenarioList listTranscriptionScenarios(String workspaceId) throws IOException, InterruptedException {
        return listTranscriptionScenarios(workspaceId, null);
    }

    /** Возвращает страницу сценариев транскрибации. */
    public TranscriptionScenarioList listTranscriptionScenarios(String workspaceId, ListTranscriptionScenariosParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-scenarios");
        return transport.json("GET", path, params == null ? null : params.values(), null, TranscriptionScenarioList.class);
    }

    /** Возвращает сценарий транскрибации. */
    public TranscriptionScenarioItemResponse getTranscriptionScenario(String workspaceId, String scenarioId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-scenarios", segment(scenarioId));
        return transport.json("GET", path, null, null, TranscriptionScenarioItemResponse.class);
    }

    /** Устанавливает состояние активности сценария транскрибации. */
    public TranscriptionScenarioItemResponse setTranscriptionScenarioActive(String workspaceId, String scenarioId, ActivationRequest input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-scenarios", segment(scenarioId), "activation");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("POST", path, null, input, TranscriptionScenarioItemResponse.class);
    }

    /** Запускает обработку записей по сценарию транскрибации. */
    public TranscriptionScenarioExecutionItemResponse startTranscriptionScenarioExecution(String workspaceId, String scenarioId, TranscriptionScenarioExecutionCreate input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-scenarios", segment(scenarioId), "executions");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("POST", path, null, input, TranscriptionScenarioExecutionItemResponse.class);
    }

    /** Возвращает страницу запусков сценария транскрибации. Использует параметры сервера по умолчанию. */
    public TranscriptionScenarioExecutionList listTranscriptionScenarioExecutions(String workspaceId, String scenarioId) throws IOException, InterruptedException {
        return listTranscriptionScenarioExecutions(workspaceId, scenarioId, null);
    }

    /** Возвращает страницу запусков сценария транскрибации. */
    public TranscriptionScenarioExecutionList listTranscriptionScenarioExecutions(String workspaceId, String scenarioId, ListTranscriptionScenarioExecutionsParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-scenarios", segment(scenarioId), "executions");
        return transport.json("GET", path, params == null ? null : params.values(), null, TranscriptionScenarioExecutionList.class);
    }

    /** Запускает транскрибацию аудиозаписи. */
    public TranscriptionRunItemResponse startTranscriptionRun(String workspaceId, String recordingId, TranscriptionRunCreate input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId), "transcription-runs");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("POST", path, null, input, TranscriptionRunItemResponse.class);
    }

    /** Возвращает страницу запусков транскрибации. Использует параметры сервера по умолчанию. */
    public TranscriptionRunList listTranscriptionRuns(String workspaceId) throws IOException, InterruptedException {
        return listTranscriptionRuns(workspaceId, null);
    }

    /** Возвращает страницу запусков транскрибации. */
    public TranscriptionRunList listTranscriptionRuns(String workspaceId, ListTranscriptionRunsParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-runs");
        return transport.json("GET", path, params == null ? null : params.values(), null, TranscriptionRunList.class);
    }

    /** Возвращает запуск транскрибации по идентификатору. */
    public TranscriptionRunItemResponse getTranscriptionRun(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-runs", segment(runId));
        return transport.json("GET", path, null, null, TranscriptionRunItemResponse.class);
    }

    /** Возвращает текст расшифровки аудиозаписи. */
    public TranscriptItemResponse getRecordingTranscript(String workspaceId, String recordingId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId), "transcript");
        return transport.json("GET", path, null, null, TranscriptItemResponse.class);
    }

    /** Возвращает текст расшифровки указанного запуска. */
    public TranscriptItemResponse getTranscript(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-runs", segment(runId), "transcript");
        return transport.json("GET", path, null, null, TranscriptItemResponse.class);
    }

    /** Возвращает поток файла с текстом расшифровки. Закройте возвращённый файл после чтения. */
    public FileResponse exportTranscript(String workspaceId, String runId, TranscriptFormat format) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-runs", segment(runId), "transcript", "export");
        var parameters = new RequestParameters();
        parameters.query("format", Objects.requireNonNull(format, "Укажите формат экспорта.").value());
        return transport.file(path, parameters);
    }

    /** Создаёт повторную попытку транскрибации. */
    public TranscriptionRunItemResponse retryTranscriptionRun(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-runs", segment(runId), "retry");
        return transport.json("POST", path, null, null, TranscriptionRunItemResponse.class);
    }

    /** Отменяет запуск транскрибации. */
    public TranscriptionRunItemResponse cancelTranscriptionRun(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-runs", segment(runId), "cancel");
        return transport.json("POST", path, null, null, TranscriptionRunItemResponse.class);
    }

    /** Аннулирует запуск транскрибации. */
    public TranscriptionRunItemResponse annulTranscriptionRun(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "transcription-runs", segment(runId), "annul");
        return transport.json("POST", path, null, null, TranscriptionRunItemResponse.class);
    }

    /** Ищет критерии анализа в пространстве. Использует параметры сервера по умолчанию. */
    public AnalysisCriterionSearchResponse searchAnalysisCriteria(String workspaceId) throws IOException, InterruptedException {
        return searchAnalysisCriteria(workspaceId, null);
    }

    /** Ищет критерии анализа в пространстве. */
    public AnalysisCriterionSearchResponse searchAnalysisCriteria(String workspaceId, SearchAnalysisCriteriaParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-criteria");
        return transport.json("GET", path, params == null ? null : params.values(), null, AnalysisCriterionSearchResponse.class);
    }

    /** Возвращает страницу сценариев анализа. Использует параметры сервера по умолчанию. */
    public AnalysisScenarioList listAnalysisScenarios(String workspaceId) throws IOException, InterruptedException {
        return listAnalysisScenarios(workspaceId, null);
    }

    /** Возвращает страницу сценариев анализа. */
    public AnalysisScenarioList listAnalysisScenarios(String workspaceId, ListAnalysisScenariosParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-scenarios");
        return transport.json("GET", path, params == null ? null : params.values(), null, AnalysisScenarioList.class);
    }

    /** Возвращает сценарий анализа. */
    public AnalysisScenarioItemResponse getAnalysisScenario(String workspaceId, String scenarioId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-scenarios", segment(scenarioId));
        return transport.json("GET", path, null, null, AnalysisScenarioItemResponse.class);
    }

    /** Устанавливает состояние активности сценария анализа. */
    public AnalysisScenarioItemResponse setAnalysisScenarioActive(String workspaceId, String scenarioId, ActivationRequest input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-scenarios", segment(scenarioId), "activation");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("POST", path, null, input, AnalysisScenarioItemResponse.class);
    }

    /** Запускает обработку записей по сценарию анализа. */
    public AnalysisScenarioExecutionItemResponse startAnalysisScenarioExecution(String workspaceId, String scenarioId, AnalysisScenarioExecutionCreate input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-scenarios", segment(scenarioId), "executions");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("POST", path, null, input, AnalysisScenarioExecutionItemResponse.class);
    }

    /** Возвращает страницу запусков сценария анализа. Использует параметры сервера по умолчанию. */
    public AnalysisScenarioExecutionList listAnalysisScenarioExecutions(String workspaceId, String scenarioId) throws IOException, InterruptedException {
        return listAnalysisScenarioExecutions(workspaceId, scenarioId, null);
    }

    /** Возвращает страницу запусков сценария анализа. */
    public AnalysisScenarioExecutionList listAnalysisScenarioExecutions(String workspaceId, String scenarioId, ListAnalysisScenarioExecutionsParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-scenarios", segment(scenarioId), "executions");
        return transport.json("GET", path, params == null ? null : params.values(), null, AnalysisScenarioExecutionList.class);
    }

    /** Запускает анализ аудиозаписи. */
    public AnalysisRunItemResponse startAnalysisRun(String workspaceId, String recordingId, AnalysisRunCreate input) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId), "analysis-runs");
        Objects.requireNonNull(input, "Укажите данные запроса.");
        return transport.json("POST", path, null, input, AnalysisRunItemResponse.class);
    }

    /** Возвращает страницу запусков анализа. Использует параметры сервера по умолчанию. */
    public AnalysisRunList listAnalysisRuns(String workspaceId) throws IOException, InterruptedException {
        return listAnalysisRuns(workspaceId, null);
    }

    /** Возвращает страницу запусков анализа. */
    public AnalysisRunList listAnalysisRuns(String workspaceId, ListAnalysisRunsParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-runs");
        return transport.json("GET", path, params == null ? null : params.values(), null, AnalysisRunList.class);
    }

    /** Возвращает подробности запуска анализа. */
    public AnalysisRunDetailResponse getAnalysisRun(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-runs", segment(runId));
        return transport.json("GET", path, null, null, AnalysisRunDetailResponse.class);
    }

    /** Возвращает результат анализа по идентификатору результата. */
    public AnalysisRunDetailResponse getAnalysisResult(String workspaceId, String resultId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-results", segment(resultId));
        return transport.json("GET", path, null, null, AnalysisRunDetailResponse.class);
    }

    /** Создаёт повторную попытку анализа. */
    public AnalysisRunDetailResponse retryAnalysisRun(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-runs", segment(runId), "retry");
        return transport.json("POST", path, null, null, AnalysisRunDetailResponse.class);
    }

    /** Аннулирует запуск анализа. */
    public AnalysisRunDetailResponse annulAnalysisRun(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-runs", segment(runId), "annul");
        return transport.json("POST", path, null, null, AnalysisRunDetailResponse.class);
    }

    /** Отменяет запуск анализа. */
    public AnalysisRunDetailResponse cancelAnalysisRun(String workspaceId, String runId) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-runs", segment(runId), "cancel");
        return transport.json("POST", path, null, null, AnalysisRunDetailResponse.class);
    }

    /** Возвращает результат указанного запуска для аудиозаписи. Использует параметры сервера по умолчанию. */
    public AnalysisResultItemResponse getRecordingAnalysisResult(String workspaceId, String recordingId, String analysisRunId) throws IOException, InterruptedException {
        return getRecordingAnalysisResult(workspaceId, recordingId, analysisRunId, null);
    }

    /** Возвращает результат указанного запуска для аудиозаписи. */
    public AnalysisResultItemResponse getRecordingAnalysisResult(String workspaceId, String recordingId, String analysisRunId, GetRecordingAnalysisResultParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "recordings", segment(recordingId), "analysis-results", segment(analysisRunId));
        return transport.json("GET", path, params == null ? null : params.values(), null, AnalysisResultItemResponse.class);
    }

    /** Возвращает страницу результатов анализа. Использует параметры сервера по умолчанию. */
    public AnalysisResultList listAnalysisResults(String workspaceId) throws IOException, InterruptedException {
        return listAnalysisResults(workspaceId, null);
    }

    /** Возвращает страницу результатов анализа. */
    public AnalysisResultList listAnalysisResults(String workspaceId, ListAnalysisResultsParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-results");
        return transport.json("GET", path, params == null ? null : params.values(), null, AnalysisResultList.class);
    }

    /** Возвращает каталог шаблонов критериев анализа. Использует параметры сервера по умолчанию. */
    public AnalysisTemplateList listAnalysisCriterionTemplates(String workspaceId) throws IOException, InterruptedException {
        return listAnalysisCriterionTemplates(workspaceId, null);
    }

    /** Возвращает каталог шаблонов критериев анализа. */
    public AnalysisTemplateList listAnalysisCriterionTemplates(String workspaceId, ListAnalysisCriterionTemplatesParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-criterion-templates");
        return transport.json("GET", path, params == null ? null : params.values(), null, AnalysisTemplateList.class);
    }

    /** Возвращает указанную редакцию шаблона критерия анализа. Использует параметры сервера по умолчанию. */
    public AnalysisTemplateItemResponse getAnalysisCriterionTemplateVersion(String workspaceId, String templateId, int version) throws IOException, InterruptedException {
        return getAnalysisCriterionTemplateVersion(workspaceId, templateId, version, null);
    }

    /** Возвращает указанную редакцию шаблона критерия анализа. */
    public AnalysisTemplateItemResponse getAnalysisCriterionTemplateVersion(String workspaceId, String templateId, int version, GetAnalysisCriterionTemplateVersionParams params) throws IOException, InterruptedException {
        String path = String.join("/", "", "v1", "workspaces", segment(workspaceId), "analysis-criterion-templates", segment(templateId), "versions", segment(Integer.toString(version)));
        return transport.json("GET", path, params == null ? null : params.values(), null, AnalysisTemplateItemResponse.class);
    }
}
