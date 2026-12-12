package com.arraylist;

/** Виняток для операції над об'єктом, якого немає в колекції. */
public class ObjectNotFoundException extends RuntimeException {
    /**
     * Створює виняток з повідомленням.
     *
     * @param message опис помилки
     */
    public ObjectNotFoundException(String message) {
        super(message);
    }
}
