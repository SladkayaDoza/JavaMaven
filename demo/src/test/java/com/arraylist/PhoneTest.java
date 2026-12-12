package com.arraylist;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

/** Тести валідації телефону. */
class PhoneTest {
    private final Phone phone = new KeypadPhone("Apple", "iPhone 15", 128, 39999, Color.BLACK, 2023, 12);

    /** Перевіряє винятки в сетерах текстових полів. */
    @Test
    void shouldThrowWhenSetterTextIsInvalid() {
        assertThrows(InvalidFieldValueException.class, () -> phone.setBrand(""));
        assertThrows(InvalidFieldValueException.class, () -> phone.setModel("   "));
        assertThrows(InvalidFieldValueException.class, () -> phone.setColor(null));
    }

    /** Перевіряє винятки в сетерах числових полів. */
    @Test
    void shouldThrowWhenSetterNumberIsInvalid() {
        assertThrows(InvalidFieldValueException.class, () -> phone.setMemory(0));
        assertThrows(InvalidFieldValueException.class, () -> phone.setPrice(-1));
        assertThrows(InvalidFieldValueException.class, () -> phone.setPrice(Double.NaN));
        assertThrows(InvalidFieldValueException.class, () -> phone.setYear(1972));
        assertThrows(InvalidFieldValueException.class, () -> phone.setYear(Year.now().getValue() + 1));
    }

    /** Перевіряє винятки в конструкторі. */
    @Test
    void shouldThrowWhenConstructorDataIsInvalid() {
        assertThrows(InvalidFieldValueException.class,
                () -> new KeypadPhone("", "iPhone 15", 128, 39999, Color.BLACK, 2023, 12));
        assertThrows(InvalidFieldValueException.class,
                () -> new KeypadPhone("Apple", "iPhone 15", -5, 39999, Color.BLACK, 2023, 12));
        assertThrows(InvalidFieldValueException.class,
                () -> new KeypadPhone("Apple", "iPhone 15", 128, 0, Color.BLACK, 2023, 12));
    }
}
