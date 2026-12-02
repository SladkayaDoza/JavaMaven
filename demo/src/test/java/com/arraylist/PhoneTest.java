package com.arraylist;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

/** Тести валідації телефону. */
class PhoneTest {
    private final Manufacturer manufacturer = new Manufacturer("Apple", "USA");
    private final Phone phone = new Phone(manufacturer, "iPhone 15", 128, 39999, Color.BLACK, 2023);

    /** Перевіряє винятки в сетерах текстових полів. */
    @Test
    void shouldThrowWhenSetterTextIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> phone.setModel(""));
        assertThrows(IllegalArgumentException.class, () -> phone.setModel("   "));
        assertThrows(IllegalArgumentException.class, () -> phone.setColor(null));
    }

    /** Перевіряє винятки в сетерах числових полів. */
    @Test
    void shouldThrowWhenSetterNumberIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> phone.setMemory(0));
        assertThrows(IllegalArgumentException.class, () -> phone.setPrice(-1));
        assertThrows(IllegalArgumentException.class, () -> phone.setPrice(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> phone.setYear(1972));
        assertThrows(IllegalArgumentException.class, () -> phone.setYear(Year.now().getValue() + 1));
    }

    /** Перевіряє винятки в конструкторі. */
    @Test
    void shouldThrowWhenConstructorDataIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> new Phone(null, "iPhone 15", 128, 39999, Color.BLACK, 2023));
        assertThrows(IllegalArgumentException.class,
                () -> new Phone(manufacturer, "iPhone 15", -5, 39999, Color.BLACK, 2023));
        assertThrows(IllegalArgumentException.class,
                () -> new Phone(manufacturer, "iPhone 15", 128, 0, Color.BLACK, 2023));
    }
}
