package com.arraylist;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

/** Зберігання товарів магазину у файлі. */
public class PhoneFile {
    private final Path path;

    /**
     * Створює об'єкт для роботи з файлом.
     *
     * @param fileName назва файлу
     * @throws IllegalArgumentException якщо назва порожня
     */
    public PhoneFile(String fileName) {
        if (fileName == null || fileName.isBlank()) {
            throw new IllegalArgumentException("File name cannot be empty");
        }
        path = Path.of(fileName);
    }

    /**
     * Записує товари магазину у файл.
     *
     * @param store магазин
     * @throws IOException якщо не вдалося записати файл
     * @throws IllegalArgumentException якщо магазин дорівнює null
     */
    public void save(Store store) throws IOException {
        if (store == null) {
            throw new IllegalArgumentException("Store cannot be null");
        }
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (StoreItem item : store.getItems()) {
                writer.write(item.toFileString());
                writer.newLine();
            }
        }
    }

    /**
     * Зчитує товари з файлу в магазин, пропускаючи некоректні рядки.
     *
     * @param store магазин
     * @throws IOException якщо не вдалося прочитати файл
     * @throws IllegalArgumentException якщо магазин дорівнює null
     */
    public void load(Store store) throws IOException {
        if (store == null) {
            throw new IllegalArgumentException("Store cannot be null");
        }
        if (Files.notExists(path)) return;
        int number = 0;
        for (String line : Files.readAllLines(path)) {
            number++;
            if (line.isBlank()) continue;
            try {
                String[] parts = line.split(Phone.SEPARATOR, 2);
                if (parts.length != 2) {
                    throw new IllegalArgumentException("Expected quantity and phone");
                }
                store.addNewPhone(parse(parts[1]), Integer.parseInt(parts[0]));
            } catch (IllegalArgumentException e) {
                System.out.println("Line " + number + " skipped: " + e.getMessage());
            }
        }
    }

    /**
     * Створює телефон із рядка файлу без кількості. UUID в кінці рядка необов'язковий.
     *
     * @param line дані телефону
     * @return телефон відповідного типу
     * @throws IllegalArgumentException якщо рядок некоректний
     */
    private static Phone parse(String line) {
        String[] p = line.split(Phone.SEPARATOR, -1);
        int size = switch (p[0]) {
            case "KeypadPhone" -> 8;
            case "SmartPhone" -> 9;
            case "FoldablePhone" -> 10;
            case "GamingPhone" -> 11;
            default -> throw new IllegalArgumentException("Unknown type " + p[0]);
        };
        if (p.length != size && p.length != size + 1) {
            throw new IllegalArgumentException("Expected " + size + " fields and UUID, found " + p.length);
        }
        String brand = p[1];
        String model = p[2];
        int memory = Integer.parseInt(p[3]);
        double price = Double.parseDouble(p[4]);
        Color color = Color.valueOf(p[5]);
        int year = Integer.parseInt(p[6]);
        Phone phone = switch (p[0]) {
            case "KeypadPhone" -> new KeypadPhone(brand, model, memory, price, color, year, Integer.parseInt(p[7]));
            case "SmartPhone" -> new SmartPhone(brand, model, memory, price, color, year, p[7], Integer.parseInt(p[8]));
            case "FoldablePhone" -> new FoldablePhone(brand, model, memory, price, color, year, p[7],
                    Integer.parseInt(p[8]), parseBoolean(p[9]));
            default -> new GamingPhone(brand, model, memory, price, color, year, p[7],
                    Integer.parseInt(p[8]), Integer.parseInt(p[9]), parseBoolean(p[10]));
        };
        if (p.length == size + 1) {
            phone.setUuid(UUID.fromString(p[size]));
        }
        return phone;
    }

    /**
     * Перетворює текст на логічне значення.
     *
     * @param value текст
     * @return логічне значення
     * @throws IllegalArgumentException якщо текст не true і не false
     */
    private static boolean parseBoolean(String value) {
        if (!value.equals("true") && !value.equals("false")) {
            throw new IllegalArgumentException("Expected true or false, found " + value);
        }
        return value.equals("true");
    }
}
