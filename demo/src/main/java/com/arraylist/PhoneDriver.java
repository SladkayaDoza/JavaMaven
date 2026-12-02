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

        phones.add(new Phone(new Manufacturer("Apple", "USA"), "iPhone 15", 128, 39999, Color.BLACK, 2023));
        phones.add(new Phone(new Manufacturer("Samsung", "South Korea"), "Galaxy S24", 256, 34999, Color.GRAY, 2024));
        phones.add(new Phone(new Manufacturer("Xiaomi", "China"), "Redmi Note 13", 128, 9999, Color.BLUE, 2024));

        System.out.println("Phones created: " + Phone.getCount());
        System.out.println("Copy: " + new Phone(phones.get(0)));
        System.out.println("Phones created: " + Phone.getCount());

        while (true) {
            System.out.println("\n1. Create phone\n2. Show all phones\n3. Exit");
            switch (readLine("Choice: ")) {
                case "1" -> createPhone();
                case "2" -> phones.forEach(System.out::println);
                case "3" -> {
                    return;
                }
                default -> System.out.println("Choose 1, 2 or 3.");
            }
        }
    }

    /** Створює телефон із введених даних. */
    private static void createPhone() {
        try {
            phones.add(new Phone(
                    new Manufacturer(readLine("Manufacturer: "), readLine("Country: ")),
                    readLine("Model: "),
                    readInt("Memory (GB): "),
                    readDouble("Price: "),
                    readColor(),
                    readInt("Year: ")));
            System.out.println("Phone added. Phones created: " + Phone.getCount());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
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
