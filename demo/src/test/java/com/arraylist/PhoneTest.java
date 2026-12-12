package com.arraylist;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

/** Тести валідації телефону. */
class PhoneTest {
    private final Phone phone = new KeypadPhone("Apple", "iPhone 15", 128, 39999, Color.BLACK, 2023, 12);

    /** Перевіряє винятки в сетерах текстових полів. */
    @Test
    void shouldThrowWhenSetterTextIsInvalid() {
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                phone.setBrand("");
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                phone.setModel("   ");
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                phone.setColor(null);
            }
        });
    }

    /** Перевіряє винятки в сетерах числових полів. */
    @Test
    void shouldThrowWhenSetterNumberIsInvalid() {
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                phone.setMemory(0);
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                phone.setPrice(-1);
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                phone.setPrice(Double.NaN);
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                phone.setYear(1972);
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                phone.setYear(Year.now().getValue() + 1);
            }
        });
    }

    /** Перевіряє винятки в конструкторі. */
    @Test
    void shouldThrowWhenConstructorDataIsInvalid() {
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                new KeypadPhone("", "iPhone 15", 128, 39999, Color.BLACK, 2023, 12);
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                new KeypadPhone("Apple", "iPhone 15", -5, 39999, Color.BLACK, 2023, 12);
            }
        });
        assertThrows(IllegalArgumentException.class, new Executable() {
            @Override
            public void execute() {
                new KeypadPhone("Apple", "iPhone 15", 128, 0, Color.BLACK, 2023, 12);
            }
        });
    }
}
