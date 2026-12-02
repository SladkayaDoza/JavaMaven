package com.arraylist;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

class PhoneTest {
    private final Phone phone = new Phone("Apple", "iPhone 15", 128, 39999, "Black", 2023);

    @Test
    void shouldThrowWhenSetterTextIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> phone.setBrand(""));
        assertThrows(IllegalArgumentException.class, () -> phone.setModel("   "));
        assertThrows(IllegalArgumentException.class, () -> phone.setColor(null));
    }

    @Test
    void shouldThrowWhenSetterNumberIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> phone.setMemory(0));
        assertThrows(IllegalArgumentException.class, () -> phone.setPrice(-1));
        assertThrows(IllegalArgumentException.class, () -> phone.setPrice(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> phone.setYear(1972));
        assertThrows(IllegalArgumentException.class, () -> phone.setYear(Year.now().getValue() + 1));
    }

    @Test
    void shouldThrowWhenConstructorDataIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("", "iPhone 15", 128, 39999, "Black", 2023));
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("Apple", "iPhone 15", -5, 39999, "Black", 2023));
        assertThrows(IllegalArgumentException.class,
                () -> new Phone("Apple", "iPhone 15", 128, 0, "Black", 2023));
    }
}
