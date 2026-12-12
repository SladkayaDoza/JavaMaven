package com.arraylist;

import java.util.ArrayList;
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
     * @throws IllegalArgumentException якщо назва порожня
     */
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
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
