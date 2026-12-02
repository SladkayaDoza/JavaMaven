package com.arraylist;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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
}
