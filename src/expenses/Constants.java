package expenses;

import java.time.format.DateTimeFormatter;

public final class Constants {
    private Constants() {}

    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    public static final String DEFAULT_EXPORT_ALL_FILENAME = "all_expenses";
    public static final String FILE_EXTENSION_XLSX = ".xlsx";
}