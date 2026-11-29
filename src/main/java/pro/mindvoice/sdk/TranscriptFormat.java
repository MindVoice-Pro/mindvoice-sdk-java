package pro.mindvoice.sdk;

/** Формат файла с текстом расшифровки. */
public enum TranscriptFormat {
    /** Субтитры SubRip. */
    SRT("srt"),
    /** Субтитры WebVTT. */
    VTT("vtt"),
    /** Текст без временных отметок. */
    TXT("txt"),
    /** Текст с временными отметками. */
    TXT_TIMESTAMPS("txt_timestamps");

    private final String value;

    /** Хранит значение параметра format из OpenAPI. */
    TranscriptFormat(String value) {
        this.value = value;
    }

    /** Возвращает значение параметра format. */
    public String value() {
        return value;
    }
}
