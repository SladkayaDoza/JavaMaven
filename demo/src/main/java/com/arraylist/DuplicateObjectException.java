package com.arraylist;

/** Виняток для спроби отримати в колекції два однакові об'єкти. */
public class DuplicateObjectException extends IllegalArgumentException {
    /**
     * Створює виняток з повідомленням.
     *
     * @param message опис помилки
     */
    public DuplicateObjectException(String message) {
        super(message);
    }
}
