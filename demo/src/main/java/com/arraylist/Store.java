package com.arraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/** Магазин телефонів. */
public class Store {
    private String name;
    private final List<StoreItem> items = new ArrayList<>();

    /**
     * Створює порожній магазин.
     *
     * @param name назва
     * @throws IllegalArgumentException якщо назва порожня
     */
    public Store(String name) {
        setName(name);
    }

    /**
     * Повертає назву.
     *
     * @return назва
     */
    public String getName() {
        return name;
    }

    /**
     * Встановлює назву.
     *
     * @param name назва
     * @throws InvalidFieldValueException якщо назва порожня
     */
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidFieldValueException("Name cannot be empty");
        }
        this.name = name.trim();
    }

    /**
     * Повертає копію списку товарів.
     *
     * @return список товарів
     */
    public List<StoreItem> getItems() {
        return new ArrayList<>(items);
    }

    /**
     * Додає телефон або збільшує кількість наявного.
     *
     * @param ph телефон
     * @param quantity кількість
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public void addNewPhone(Phone ph, int quantity) {
        StoreItem newItem = new StoreItem(ph, quantity);
        for (StoreItem item : items) {
            if (item.getPhone().equals(ph)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        items.add(newItem);
    }

    /**
     * Замінює дані телефону в магазині. Кількість і UUID товару зберігаються.
     *
     * @param existingObject телефон, який потрібно змінити
     * @param newObject телефон з новими даними
     * @return true після оновлення
     * @throws IllegalArgumentException якщо телефон дорівнює null
     * @throws ObjectNotFoundException якщо телефону немає в магазині
     * @throws DuplicateObjectException якщо такий самий телефон уже є в магазині
     */
    public boolean update(Phone existingObject, Phone newObject) {
        if (existingObject == null || newObject == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        StoreItem target = null;
        for (StoreItem item : items) {
            if (item.getPhone().equals(existingObject)) {
                target = item;
                break;
            }
        }
        if (target == null) {
            throw new ObjectNotFoundException("Phone not found");
        }
        for (StoreItem item : items) {
            if (item != target && item.getPhone().equals(newObject)) {
                throw new DuplicateObjectException("Such phone already exists");
            }
        }
        newObject.setUuid(target.getPhone().getUuid());
        target.setPhone(newObject);
        return true;
    }

    /**
     * Видаляє телефон з магазину разом з його кількістю.
     *
     * @param existingObject телефон, який потрібно видалити
     * @return true після видалення
     * @throws IllegalArgumentException якщо телефон дорівнює null
     * @throws ObjectNotFoundException якщо телефону немає в магазині
     */
    public boolean delete(Phone existingObject) {
        if (existingObject == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        Iterator<StoreItem> iterator = items.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getPhone().equals(existingObject)) {
                iterator.remove();
                return true;
            }
        }
        throw new ObjectNotFoundException("Phone not found");
    }

    /**
     * Шукає товари за брендом.
     *
     * @param brand бренд
     * @return знайдені товари
     * @throws IllegalArgumentException якщо бренд порожній
     */
    public List<StoreItem> findByBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        List<StoreItem> found = new ArrayList<>();
        for (StoreItem item : items) {
            if (item.getPhone().getBrand().equalsIgnoreCase(brand.trim())) {
                found.add(item);
            }
        }
        return found;
    }

    /**
     * Шукає товари за кольором.
     *
     * @param color колір
     * @return знайдені товари
     * @throws IllegalArgumentException якщо колір дорівнює null
     */
    public List<StoreItem> findByColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        List<StoreItem> found = new ArrayList<>();
        for (StoreItem item : items) {
            if (item.getPhone().getColor() == color) {
                found.add(item);
            }
        }
        return found;
    }

    /**
     * Шукає товари за максимальною ціною.
     *
     * @param maxPrice максимальна ціна
     * @return знайдені товари
     * @throws IllegalArgumentException якщо ціна не є додатним числом
     */
    public List<StoreItem> findByMaxPrice(double maxPrice) {
        if (!Double.isFinite(maxPrice) || maxPrice <= 0) {
            throw new IllegalArgumentException("Max price must be a positive number");
        }
        List<StoreItem> found = new ArrayList<>();
        for (StoreItem item : items) {
            if (item.getPhone().getPrice() <= maxPrice) {
                found.add(item);
            }
        }
        return found;
    }

    /**
     * Шукає товар за UUID телефону.
     *
     * @param uuid UUID телефону
     * @return знайдений товар або null, якщо його немає
     * @throws IllegalArgumentException якщо UUID дорівнює null
     */
    public StoreItem findByUuid(UUID uuid) {
        if (uuid == null) {
            throw new IllegalArgumentException("UUID cannot be null");
        }
        for (StoreItem item : items) {
            if (item.getPhone().getUuid().equals(uuid)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Повертає рядкове подання магазину.
     *
     * @return опис магазину
     */
    @Override
    public String toString() {
        return "Store{name='" + name + "', items=" + items + "}";
    }
}
