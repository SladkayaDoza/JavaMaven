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
}
