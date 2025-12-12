package expenses;

public enum Category {
    PRODUCTS("Продукты"),
    TRANSPORT("Транспорт"),
    CAFE("Кафе и рестораны"),
    CLOTHES("Одежда и обувь"),
    HEALTH("Здоровье и аптека"),
    ENTERTAINMENT("Развлечения"),
    EDUCATION("Образование"),
    UTILITIES("ЖКХ и связь"),
    TECH("Техника и гаджеты"),
    GIFTS("Подарки"),
    TRAVEL("Путешествия"),
    OTHER("Прочее");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static void printSelectionMenu() {
        System.out.println("Выберите категорию:");
        Category[] values = values();
        for (int i = 0; i < values.length; i++) {
            System.out.printf("[%d] %s%n", i + 1, values[i].getDisplayName());
        }
    }

    public static Category fromMenuChoice(int choice) {
        Category[] values = values();
        if (choice >= 1 && choice <= values.length) {
            return values[choice - 1];
        }
        return OTHER;
    }
}