package expenses;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

public final class InputValidator {
    private InputValidator() {}

    public static int readIntegerInRange(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.printf("❌ Введите число от %d до %d: ", min, max);
            } catch (NumberFormatException e) {
                System.out.print("❌ Некорректный ввод. Попробуйте снова: ");
            }
        }
    }

    public static BigDecimal readPositiveAmount(Scanner scanner) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                BigDecimal amount = new BigDecimal(input);
                if (amount.compareTo(BigDecimal.ZERO) > 0) {
                    return amount;
                }
                System.out.print("❌ Сумма должна быть > 0: ");
            } catch (NumberFormatException e) {
                System.out.print("❌ Введите корректное число (например, 450.50): ");
            }
        }
    }

    public static LocalDate readDateWithDefaultToday(Scanner scanner) {
        System.out.printf("📅 Дата (дд.мм.гггг) [сегодня — Enter]: ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            return LocalDate.now();
        }
        try {
            return LocalDate.parse(input, Constants.DATE_FORMATTER);
        } catch (Exception e) {
            System.out.println("⚠️ Неверный формат даты. Используется сегодня.");
            return LocalDate.now();
        }
    }
}