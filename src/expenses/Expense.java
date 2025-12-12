package expenses;

import java.math.BigDecimal;
import java.time.LocalDate;

public final class Expense {
    private final LocalDate date;
    private final Category category;
    private final BigDecimal amount;

    public Expense(LocalDate date, Category category, BigDecimal amount) {
        this.date = date;
        this.category = category;
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public Category getCategory() {
        return category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | %s | %.2f ₽",
                date.format(Constants.DATE_FORMATTER),
                category.getDisplayName(),
                amount
        );
    }
}