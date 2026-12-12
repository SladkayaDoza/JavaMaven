package com.arraylist;

/** Виняток для некоректного значення поля об'єкта. */
public class InvalidFieldValueException extends IllegalArgumentException {
    /**
     * Створює виняток з повідомленням.
     *
     * @param message опис помилки
     */
    public InvalidFieldValueException(String message) {
        super(message);
    }
}
