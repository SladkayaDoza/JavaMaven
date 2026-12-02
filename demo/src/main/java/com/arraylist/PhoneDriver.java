package com.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/** Консольна програма для роботи з телефонами. */
public class PhoneDriver {
    private static final Scanner in = new Scanner(System.in);
    private static final List<Phone> phones = new ArrayList<>();

    /**
     * Запускає меню.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        System.out.println("Мухін Владислав IH-41/2");

        phones.add(new Phone("Apple", "iPhone 15", 128, 39999, Color.BLACK, 2023));
        phones.add(new Phone("Samsung", "Galaxy S24", 256, 34999, Color.GRAY, 2024));
        phones.add(new Phone("Xiaomi", "Redmi Note 13", 128, 9999, Color.BLUE, 2024));

        while (true) {
            System.out.println("\n1. Create phone\n2. Create smartphone\n3. Create keypad phone\n4. Show all phones\n5. Exit");
            String choice = readLine("Choice: ");
            switch (choice) {
                case "1", "2", "3" -> createPhone(choice);
                case "4" -> showPhones();
                case "5" -> {
                    return;
                }
                default -> System.out.println("Choose a number from 1 to 5.");
            }
        }
    }

    /**
     * Створює телефон вибраного типу із введених даних.
     *
     * @param type пункт меню
     */
    private static void createPhone(String type) {
        try {
            String brand = readLine("Brand: ");
            String model = readLine("Model: ");
            int memory = readInt("Memory (GB): ");
            double price = readDouble("Price: ");
            Color color = readColor();
            int year = readInt("Year: ");
            Phone phone = switch (type) {
                case "2" -> new SmartPhone(brand, model, memory, price, color, year, readLine("OS: "), readInt("PPI: "));
                case "3" -> new KeypadPhone(brand, model, memory, price, color, year, readInt("Buttons: "));
                default -> new Phone(brand, model, memory, price, color, year);
            };
            phones.add(phone);
            System.out.println("Phone added.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Виводить усі телефони. */
    private static void showPhones() {
        for (Phone phone : phones) {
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
}
