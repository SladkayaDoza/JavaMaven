package com.arraylist;

import java.util.UUID;

/** Об'єкт з унікальним ідентифікатором. */
public interface Identifiable {
    /**
     * Повертає унікальний ідентифікатор.
     *
     * @return UUID об'єкта
     */
    UUID getUuid();

    /**
     * Перетворює рядок у UUID, приймаючи лише повний формат 8-4-4-4-12.
     *
     * @param text рядок з UUID
     * @return UUID
     * @throws IllegalArgumentException якщо формат некоректний
     */
    static UUID parseUuid(String text) {
        if (text == null || !text.trim().matches("[0-9a-fA-F]{8}(-[0-9a-fA-F]{4}){3}-[0-9a-fA-F]{12}")) {
            throw new IllegalArgumentException("Invalid UUID: " + text);
        }
        return UUID.fromString(text.trim());
    }
}
