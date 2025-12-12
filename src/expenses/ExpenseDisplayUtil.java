package expenses;

import java.math.BigDecimal;
import java.util.Map;

public final class ExpenseDisplayUtil {
    private ExpenseDisplayUtil() {}

    public static void printCategoryStatistics(
            Category category,
            BigDecimal categoryAmount,
            BigDecimal totalAmount
    ) {
        double percentage = calculatePercentage(categoryAmount, totalAmount);
        System.out.printf("  %s: %.2f ₽ (%.1f%%)%n",
                category.getDisplayName(), categoryAmount, percentage);
    }

    public static void printDetailedCategoryReport(
            Category category,
            BigDecimal categoryAmount,
            BigDecimal totalAmount
    ) {
        double percentage = calculatePercentage(categoryAmount, totalAmount);
        System.out.printf("%n📈 Статистика по категории «%s»:%n", category.getDisplayName());
        System.out.printf("  Потрачено: %.2f ₽%n", categoryAmount);
        System.out.printf("  Доля от общих трат: %.1f%%%n", percentage);
    }

    private static double calculatePercentage(BigDecimal part, BigDecimal whole) {
        if (whole.compareTo(BigDecimal.ZERO) == 0) {
            return 0.0;
        }
        return part.divide(whole, 4, BigDecimal.ROUND_HALF_UP)
                .multiply(BigDecimal.valueOf(100))
                .doubleValue();
    }

    public static void printOverallCategorySummary(Map<Category, BigDecimal> amountsByCategory, BigDecimal total) {
        System.out.println("\nПо категориям:");
        for (Map.Entry<Category, BigDecimal> entry : amountsByCategory.entrySet()) {
            printCategoryStatistics(entry.getKey(), entry.getValue(), total);
        }
    }
}