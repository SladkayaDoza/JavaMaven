package com.arraylist;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** Тести власних винятків магазину. */
class StoreTest {
    private final Store store = new Store("Phone Store");
    private final Phone nokia = new KeypadPhone("Nokia", "3310", 1, 1500, Color.BLUE, 2000, 12);
    private final Phone apple = new SmartPhone("Apple", "iPhone 15", 128, 39999, Color.BLACK, 2023, "iOS", 460);

    /** Перевіряє виняток при видаленні телефону, якого немає в магазині. */
    @Test
    void shouldThrowObjectNotFoundExceptionWhenDeletingNonExistingPhone() {
        store.addNewPhone(nokia, 1);

        assertThrows(ObjectNotFoundException.class, () -> store.delete(apple));
    }

    /** Перевіряє виняток при зміні телефону, якого немає в магазині. */
    @Test
    void shouldThrowObjectNotFoundExceptionWhenUpdatingNonExistingPhone() {
        assertThrows(ObjectNotFoundException.class, () -> store.update(apple, apple.copy()));
    }

    /** Перевіряє виняток, коли зміна робить телефон копією іншого товару. */
    @Test
    void shouldThrowDuplicateObjectExceptionWhenUpdateCreatesDuplicate() {
        store.addNewPhone(nokia, 1);
        store.addNewPhone(apple, 1);

        assertThrows(DuplicateObjectException.class, () -> store.update(apple, nokia.copy()));
    }

    /** Перевіряє виняток при додаванні телефону з некоректною кількістю. */
    @Test
    void shouldThrowInvalidFieldValueExceptionWhenQuantityIsNotPositive() {
        assertThrows(InvalidFieldValueException.class, () -> store.addNewPhone(nokia, 0));
    }
}
