package com.arraylist;

import java.util.ArrayList;
import java.util.List;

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
     * Повертає рядкове подання магазину.
     *
     * @return опис магазину
     */
    @Override
    public String toString() {
        return "Store{name='" + name + "', items=" + items + "}";
    }
}
