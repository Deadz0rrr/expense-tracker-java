package expenses;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ExpenseManager {
    private final List<Expense> expenses = new ArrayList<>();

    public void addExpense(LocalDate date, Category category, BigDecimal amount) {
        validateAmount(amount);
        expenses.add(new Expense(date, category, amount));
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Сумма траты должна быть положительным числом");
        }
    }

    public BigDecimal calculateTotalAmount() {
        return sumAmounts(expenses);
    }

    public BigDecimal calculateAmountForCategory(Category category) {
        return sumAmounts(filterByCategory(category));
    }

    public Map<Category, BigDecimal> calculateAmountsByCategory() {
        return expenses.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)
                ));
    }

    public List<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }

    public List<Expense> getExpensesByCategory(Category category) {
        return filterByCategory(category);
    }

    public List<Expense> getExpensesByDate(LocalDate date) {
        return expenses.stream()
                .filter(expense -> expense.getDate().equals(date))
                .collect(Collectors.toList());
    }

    private BigDecimal sumAmounts(List<Expense> expenseList) {
        return expenseList.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private List<Expense> filterByCategory(Category category) {
        return expenses.stream()
                .filter(expense -> expense.getCategory() == category)
                .collect(Collectors.toList());
    }
}