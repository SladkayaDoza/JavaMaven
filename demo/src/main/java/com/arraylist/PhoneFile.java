package com.arraylist;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Зберігання телефонів у файлі. */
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
     * Записує телефони у файл.
     *
     * @param phones список телефонів
     * @throws IOException якщо не вдалося записати файл
     * @throws IllegalArgumentException якщо список дорівнює null
     */
    public void save(List<Phone> phones) throws IOException {
        if (phones == null) {
            throw new IllegalArgumentException("Phones cannot be null");
        }
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (Phone phone : phones) {
                writer.write(phone.toFileString());
                writer.newLine();
            }
        }
    }

    /**
     * Зчитує телефони з файлу, пропускаючи некоректні рядки.
     *
     * @return список телефонів, порожній, якщо файлу немає
     * @throws IOException якщо не вдалося прочитати файл
     */
    public List<Phone> load() throws IOException {
        List<Phone> phones = new ArrayList<>();
        if (Files.notExists(path)) return phones;
        int number = 0;
        for (String line : Files.readAllLines(path)) {
            number++;
            if (line.isBlank()) continue;
            try {
                phones.add(parse(line));
            } catch (IllegalArgumentException e) {
                System.out.println("Line " + number + " skipped: " + e.getMessage());
            }
        }
        return phones;
    }

    /**
     * Створює телефон із рядка файлу.
     *
     * @param line рядок файлу
     * @return телефон відповідного типу
     * @throws IllegalArgumentException якщо рядок некоректний
     */
    private static Phone parse(String line) {
        String[] p = line.split(Phone.SEPARATOR, -1);
        int size = switch (p[0]) {
            case "Phone" -> 7;
            case "KeypadPhone" -> 8;
            case "SmartPhone" -> 9;
            case "FoldablePhone" -> 10;
            case "GamingPhone" -> 11;
            default -> throw new IllegalArgumentException("Unknown type " + p[0]);
        };
        if (p.length != size) {
            throw new IllegalArgumentException("Expected " + size + " fields, found " + p.length);
        }
        String brand = p[1];
        String model = p[2];
        int memory = Integer.parseInt(p[3]);
        double price = Double.parseDouble(p[4]);
        Color color = Color.valueOf(p[5]);
        int year = Integer.parseInt(p[6]);
        return switch (p[0]) {
            case "KeypadPhone" -> new KeypadPhone(brand, model, memory, price, color, year, Integer.parseInt(p[7]));
            case "SmartPhone" -> new SmartPhone(brand, model, memory, price, color, year, p[7], Integer.parseInt(p[8]));
            case "FoldablePhone" -> new FoldablePhone(brand, model, memory, price, color, year, p[7],
                    Integer.parseInt(p[8]), parseBoolean(p[9]));
            case "GamingPhone" -> new GamingPhone(brand, model, memory, price, color, year, p[7],
                    Integer.parseInt(p[8]), Integer.parseInt(p[9]), parseBoolean(p[10]));
            default -> new Phone(brand, model, memory, price, color, year);
        };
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
