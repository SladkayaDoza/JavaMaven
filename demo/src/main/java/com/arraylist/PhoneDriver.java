package com.arraylist;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/** Консольна програма для роботи з телефонами. */
public class PhoneDriver {
    private static final Scanner in = new Scanner(System.in);
    private static final List<Phone> phones = new ArrayList<>();
    private static final PhoneFile file = new PhoneFile("input.txt");

    /**
     * Запускає меню.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        System.out.println("Мухін Владислав IH-41/2");

        try {
            phones.addAll(file.load());
        } catch (IOException e) {
            System.out.println("Cannot read file: " + e.getMessage());
            return;
        }

        while (true) {
            System.out.println("\n1. Search phone\n2. Create phone\n3. Show all phones\n4. Exit");
            switch (readLine("Choice: ")) {
                case "1" -> searchPhones();
                case "2" -> createPhone();
                case "3" -> showPhones(phones, "No phones.");
                case "4" -> {
                    savePhones();
                    return;
                }
                default -> System.out.println("Choose a number from 1 to 4.");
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
                case "2" -> new KeypadPhone(brand, model, memory, price, color, year, readInt("Buttons: "));
                case "3" -> new SmartPhone(brand, model, memory, price, color, year, readLine("OS: "), readInt("PPI: "));
                case "4" -> new FoldablePhone(brand, model, memory, price, color, year, readLine("OS: "), readInt("PPI: "),
                        readBoolean("Folded"));
                case "5" -> new GamingPhone(brand, model, memory, price, color, year, readLine("OS: "), readInt("PPI: "),
                        readInt("Refresh rate (Hz): "), readBoolean("Game mode"));
                default -> new Phone(brand, model, memory, price, color, year);
            };
            phones.add(phone);
            System.out.println("Phone added.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Виконує пошук за вибраним критерієм або повертає до головного меню. */
    private static void searchPhones() {
        while (true) {
            System.out.println("\n1. By brand\n2. By color\n3. By max price\n0. Back");
            switch (readLine("Criterion: ")) {
                case "1" -> showFound(findByBrand(readLine("Brand: ")));
                case "2" -> showFound(findByColor(readColor()));
                case "3" -> showFound(findByMaxPrice(readDouble("Max price: ")));
                case "0" -> {
                    return;
                }
                default -> System.out.println("Choose a number from 0 to 3.");
            }
        }
    }

    /**
     * Виводить результат пошуку.
     *
     * @param found знайдені телефони
     */
    private static void showFound(List<Phone> found) {
        showPhones(found, "Nothing found.");
    }

    /**
     * Шукає телефони за брендом.
     *
     * @param brand бренд
     * @return знайдені телефони
     */
    private static List<Phone> findByBrand(String brand) {
        List<Phone> found = new ArrayList<>();
        for (Phone phone : phones) {
            if (phone.getBrand().equalsIgnoreCase(brand)) {
                found.add(phone);
            }
        }
        return found;
    }

    /**
     * Шукає телефони за кольором.
     *
     * @param color колір
     * @return знайдені телефони
     */
    private static List<Phone> findByColor(Color color) {
        List<Phone> found = new ArrayList<>();
        for (Phone phone : phones) {
            if (phone.getColor() == color) {
                found.add(phone);
            }
        }
        return found;
    }

    /**
     * Шукає телефони за максимальною ціною.
     *
     * @param maxPrice максимальна ціна
     * @return знайдені телефони
     */
    private static List<Phone> findByMaxPrice(double maxPrice) {
        List<Phone> found = new ArrayList<>();
        for (Phone phone : phones) {
            if (phone.getPrice() <= maxPrice) {
                found.add(phone);
            }
        }
        return found;
    }

    /** Записує телефони у файл. */
    private static void savePhones() {
        try {
            file.save(phones);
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
            System.out.println("\n1. Phone\n2. Keypad phone\n3. Smartphone\n4. Foldable phone\n5. Gaming phone\n0. Back");
            String type = readLine("Type: ");
            if (type.matches("[0-5]")) return type;
            System.out.println("Choose a number from 0 to 5.");
        }
    }

    /**
     * Виводить телефони зі списку.
     *
     * @param list список телефонів
     * @param emptyMessage повідомлення для порожнього списку
     */
    private static void showPhones(List<Phone> list, String emptyMessage) {
        if (list.isEmpty()) {
            System.out.println(emptyMessage);
        }
        for (Phone phone : list) {
            System.out.println(phone);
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
