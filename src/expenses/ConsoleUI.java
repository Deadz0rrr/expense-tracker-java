package expenses;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {
    private final ExpenseManager expenseManager;
    private final Scanner scanner;

    public ConsoleUI(ExpenseManager expenseManager) {
        this.expenseManager = expenseManager;
        this.scanner = new Scanner(System.in);
    }

    public void startInteractiveSession() {
        printWelcomeMessage();
        while (true) {
            try {
                displayMainMenu();
                int option = InputValidator.readIntegerInRange(scanner, 0, 5);
                processMenuOption(option);
                if (option == 0) break;
            } catch (Exception e) {
                System.err.println("❗ Непредвиденная ошибка: " + e.getMessage());
                System.err.println("Приложение продолжает работу.");
                // Для отладки можно раскомментировать:
                // e.printStackTrace();
            }
        }
        scanner.close();
    }

    private void printWelcomeMessage() {
        System.out.println("โปรแแรม ✨ Личный учёт трат ✨");
        System.out.println("Разработано Мостыкановым А.В. (ИКБ-41, СПбГУТ)");
    }

    private void displayMainMenu() {
        System.out.println("\n=== МЕНЮ ===");
        System.out.println("1. Добавить трату");
        System.out.println("2. Показать общую статистику");
        System.out.println("3. Статистика по категории");
        System.out.println("4. Экспортировать ВСЕ траты в Excel");
        System.out.println("5. Экспортировать траты по категории в Excel");
        System.out.println("0. Выход");
        System.out.print("→ Выберите действие: ");
    }

    private void processMenuOption(int option) {
        switch (option) {
            case 1 -> addNewExpense();
            case 2 -> showOverallStatistics();
            case 3 -> showCategoryStatistics();
            case 4 -> exportAllExpenses();
            case 5 -> exportExpensesByCategory();
            case 0 -> System.out.println("До новых встреч! 😊");
        }
    }

    private void addNewExpense() {
        System.out.println("\n➕ ДОБАВЛЕНИЕ ТРАТЫ");
        Category.printSelectionMenu();
        int choice = InputValidator.readIntegerInRange(scanner, 1, Category.values().length);
        Category category = Category.fromMenuChoice(choice);
        BigDecimal amount = InputValidator.readPositiveAmount(scanner);
        LocalDate date = InputValidator.readDateWithDefaultToday(scanner);
        try {
            expenseManager.addExpense(date, category, amount);
            System.out.println("✅ Трата добавлена: " + new Expense(date, category, amount));
        } catch (Exception e) {
            System.err.println("❌ Ошибка: " + e.getMessage());
        }
    }

    private void showOverallStatistics() {
        BigDecimal total = expenseManager.calculateTotalAmount();
        System.out.println("\n📊 === ОБЩАЯ СТАТИСТИКА ===");
        System.out.printf("Всего потрачено: %.2f ₽%n", total);

        if (total.compareTo(BigDecimal.ZERO) == 0) {
            System.out.println("Нет записанных трат.");
            return;
        }

        Map<Category, BigDecimal> amounts = expenseManager.calculateAmountsByCategory();
        ExpenseDisplayUtil.printOverallCategorySummary(amounts, total);
    }

    private void showCategoryStatistics() {
        Category.printSelectionMenu();
        System.out.print("→ Введите номер категории: ");
        int choice = InputValidator.readIntegerInRange(scanner, 1, Category.values().length);
        Category category = Category.fromMenuChoice(choice);

        BigDecimal amount = expenseManager.calculateAmountForCategory(category);
        BigDecimal total = expenseManager.calculateTotalAmount();
        ExpenseDisplayUtil.printDetailedCategoryReport(category, amount, total);

        List<Expense> list = expenseManager.getExpensesByCategory(category);
        if (list.isEmpty()) {
            System.out.println("  Трат по этой категории пока нет.");
        } else {
            System.out.println("  Все траты по этой категории:");
            list.forEach(System.out::println);
        }
    }

    private void exportAllExpenses() {
        System.out.printf("📁 Имя файла [по умолчанию: %s]: ", Constants.DEFAULT_EXPORT_ALL_FILENAME);
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = Constants.DEFAULT_EXPORT_ALL_FILENAME;
        ExcelExporter.exportExpensesToExcel(expenseManager.getAllExpenses(), name);
    }

    private void exportExpensesByCategory() {
        Category.printSelectionMenu();
        System.out.print("→ Экспортировать по категории (номер): ");
        int choice = InputValidator.readIntegerInRange(scanner, 1, Category.values().length);
        Category category = Category.fromMenuChoice(choice);
        String fileName = category.name().toLowerCase() + "_expenses";
        ExcelExporter.exportExpensesToExcel(expenseManager.getExpensesByCategory(category), fileName);
    }
}