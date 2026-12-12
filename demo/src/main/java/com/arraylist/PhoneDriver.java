package com.arraylist;

import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Консольна програма для роботи з телефонами. */
public class PhoneDriver {
    private static final Scanner in = new Scanner(System.in);
    private static final Store store = new Store("Phone Store");
    private static final PhoneFile file = new PhoneFile("input.txt");

    /** Порівнює товари за ціною телефону. */
    private static final Comparator<StoreItem> BY_PRICE = new Comparator<StoreItem>() {
        @Override
        public int compare(StoreItem o1, StoreItem o2) {
            return o1.getPhone().compareTo(o2.getPhone());
        }
    };

    /** Порівнює товари за брендом без урахування регістру. */
    private static final Comparator<StoreItem> BY_BRAND = new Comparator<StoreItem>() {
        @Override
        public int compare(StoreItem o1, StoreItem o2) {
            return o1.getPhone().getBrand().compareToIgnoreCase(o2.getPhone().getBrand());
        }
    };

    /** Порівнює товари за роком випуску. */
    private static final Comparator<StoreItem> BY_YEAR = new Comparator<StoreItem>() {
        @Override
        public int compare(StoreItem o1, StoreItem o2) {
            return Integer.compare(o1.getPhone().getYear(), o2.getPhone().getYear());
        }
    };

    /**
     * Запускає меню.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        System.out.println("Мухін Владислав IH-41/2");

        try {
            file.load(store);
        } catch (IOException e) {
            System.out.println("Cannot read file: " + e.getMessage());
            return;
        }

        try {
            runMenu();
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended.");
        }
        savePhones();
    }

    /** Показує головне меню до вибору виходу. */
    private static void runMenu() {
        while (true) {
            System.out.println("\n1. Search phone\n2. Create phone\n3. Show all phones\n4. Show sorted phones\n5. Exit");
            switch (readLine("Choice: ")) {
                case "1" -> searchPhones();
                case "2" -> createPhone();
                case "3" -> showItems(store.getItems(), "No phones.");
                case "4" -> showSorted();
                case "5" -> {
                    return;
                }
                default -> System.out.println("Choose a number from 1 to 5.");
            }
        }
    }

    /** Створює телефон вибраного типу або повертає до головного меню. */
    private static void createPhone() {
        String type = readType();
        if (type.equals("0")) return;
        try {
            String brand = readLine("Brand: ");
            String model = readLine("Model: ");
            int memory = readInt("Memory (GB): ");
            double price = readDouble("Price: ");
            Color color = readColor();
            int year = readInt("Year: ");
            Phone phone = switch (type) {
                case "1" -> new KeypadPhone(brand, model, memory, price, color, year, readInt("Buttons: "));
                case "2" -> new SmartPhone(brand, model, memory, price, color, year, readLine("OS: "), readInt("PPI: "));
                case "3" -> new FoldablePhone(brand, model, memory, price, color, year, readLine("OS: "), readInt("PPI: "),
                        readBoolean("Folded"));
                default -> new GamingPhone(brand, model, memory, price, color, year, readLine("OS: "), readInt("PPI: "),
                        readInt("Refresh rate (Hz): "), readBoolean("Game mode"));
            };
            store.addNewPhone(phone, readInt("Quantity: "));
            System.out.println("Phone added.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Виконує пошук за вибраним критерієм або повертає до головного меню. */
    private static void searchPhones() {
        while (true) {
            System.out.println("\n1. By brand\n2. By color\n3. By max price\n0. Back");
            try {
                switch (readLine("Criterion: ")) {
                    case "1" -> showFound(store.findByBrand(readLine("Brand: ")));
                    case "2" -> showFound(store.findByColor(readColor()));
                    case "3" -> showFound(store.findByMaxPrice(readDouble("Max price: ")));
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Choose a number from 0 to 3.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    /**
     * Виводить результат пошуку.
     *
     * @param found знайдені товари
     */
    private static void showFound(List<StoreItem> found) {
        showItems(found, "Nothing found.");
    }

    /** Виводить товари, відсортовані за вибраним критерієм, або повертає до головного меню. */
    private static void showSorted() {
        while (true) {
            System.out.println("\n1. By price\n2. By brand\n3. By year\n0. Back");
            switch (readLine("Sort: ")) {
                case "1" -> showSorted(BY_PRICE);
                case "2" -> showSorted(BY_BRAND);
                case "3" -> showSorted(BY_YEAR);
                case "0" -> {
                    return;
                }
                default -> System.out.println("Choose a number from 0 to 3.");
            }
        }
    }

    /**
     * Сортує копію списку товарів і виводить її.
     *
     * @param comparator критерій сортування
     */
    private static void showSorted(Comparator<StoreItem> comparator) {
        List<StoreItem> items = store.getItems();
        items.sort(comparator);
        showItems(items, "No phones.");
    }

    /** Записує товари у файл. */
    private static void savePhones() {
        try {
            file.save(store);
        } catch (IOException e) {
            System.out.println("Cannot write file: " + e.getMessage());
        }
    }

    /**
     * Зчитує тип телефону.
     *
     * @return номер типу або 0 для повернення
     */
    private static String readType() {
        while (true) {
            System.out.println("\n1. Keypad phone\n2. Smartphone\n3. Foldable phone\n4. Gaming phone\n0. Back");
            String type = readLine("Type: ");
            if (type.matches("[0-4]")) return type;
            System.out.println("Choose a number from 0 to 4.");
        }
    }

    /**
     * Виводить товари зі списку.
     *
     * @param list список товарів
     * @param emptyMessage повідомлення для порожнього списку
     */
    private static void showItems(List<StoreItem> list, String emptyMessage) {
        if (list.isEmpty()) {
            System.out.println(emptyMessage);
        }
        for (StoreItem item : list) {
            System.out.println(item);
        }
    }

    /**
     * Зчитує непорожній рядок.
     *
     * @param prompt підказка
     * @return введений рядок
     */
    private static String readLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.println("Value cannot be empty.");
        }
    }

    /**
     * Зчитує ціле число.
     *
     * @param prompt підказка
     * @return введене число
     */
    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter an integer.");
            }
        }
    }

    /**
     * Зчитує дробове число.
     *
     * @param prompt підказка
     * @return введене число
     */
    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt).replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Enter a number.");
            }
        }
    }

    /**
     * Зчитує колір.
     *
     * @return введений колір
     */
    private static Color readColor() {
        while (true) {
            try {
                return Color.valueOf(readLine("Color " + Arrays.toString(Color.values()) + ": ").toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("Choose a color from the list.");
            }
        }
    }

    /**
     * Зчитує логічне значення.
     *
     * @param prompt підказка
     * @return true, якщо введено y
     */
    private static boolean readBoolean(String prompt) {
        while (true) {
            switch (readLine(prompt + " (y/n): ").toLowerCase()) {
                case "y" -> {
                    return true;
                }
                case "n" -> {
                    return false;
                }
                default -> System.out.println("Enter y or n.");
            }
        }
    }
}
