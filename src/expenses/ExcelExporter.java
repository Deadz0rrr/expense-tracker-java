package expenses;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public final class ExcelExporter {
    private ExcelExporter() {}

    public static void exportExpensesToExcel(List<Expense> expenses, String baseFileName) {
        if (expenses.isEmpty()) {
            System.out.println("⚠️ Нет данных для экспорта.");
            return;
        }

        String fullFileName = ensureXlsxExtension(baseFileName);
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = createExpensesSheet(workbook, expenses);
            autoSizeColumns(sheet, 3);
            saveWorkbook(workbook, fullFileName);
            System.out.println("✅ Экспорт завершён: " + fullFileName);
        } catch (IOException e) {
            System.err.println("❌ Ошибка при создании Excel: " + e.getMessage());
        }
    }

    private static Sheet createExpensesSheet(Workbook workbook, List<Expense> expenses) {
        Sheet sheet = workbook.createSheet("Траты");
        createHeaderRow(sheet);
        fillDataRows(sheet, expenses);
        return sheet;
    }

    private static void createHeaderRow(Sheet sheet) {
        Row headerRow = sheet.createRow(0);
        String[] headers = {"Дата", "Категория", "Сумма (₽)"};
        CellStyle headerStyle = createHeaderStyle(sheet.getWorkbook());
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }
    }

    private static CellStyle createHeaderStyle(Workbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        return style;
    }

    private static void fillDataRows(Sheet sheet, List<Expense> expenses) {
        for (int i = 0; i < expenses.size(); i++) {
            Expense expense = expenses.get(i);
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(expense.getDate().format(Constants.DATE_FORMATTER));
            row.createCell(1).setCellValue(expense.getCategory().getDisplayName());
            row.createCell(2).setCellValue(expense.getAmount().doubleValue());
        }
    }

    private static void autoSizeColumns(Sheet sheet, int columnCount) {
        for (int i = 0; i < columnCount; i++) {
            sheet.autoSizeColumn(i);
        }
    }

    private static void saveWorkbook(Workbook workbook, String fileName) throws IOException {
        try (FileOutputStream out = new FileOutputStream(fileName)) {
            workbook.write(out);
        }
    }

    private static String ensureXlsxExtension(String fileName) {
        if (!fileName.endsWith(Constants.FILE_EXTENSION_XLSX)) {
            return fileName + Constants.FILE_EXTENSION_XLSX;
        }
        return fileName;
    }
}