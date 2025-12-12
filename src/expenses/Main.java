package expenses;

public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        ConsoleUI ui = new ConsoleUI(manager);
        ui.startInteractiveSession();
    }
}