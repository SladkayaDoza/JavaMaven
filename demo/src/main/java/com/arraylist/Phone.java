package com.arraylist;

import java.time.Year;
import java.util.Objects;

/** Телефон із перевіркою коректності даних. */
public class Phone {
    private static final int MIN_YEAR = 1973;
    private static int count;

    private Manufacturer manufacturer;
    private String model;
    private int memory;
    private double price;
    private Color color;
    private int year;

    /**
     * Створює телефон.
     *
     * @param manufacturer виробник
     * @param model модель
     * @param memory обсяг пам'яті в ГБ
     * @param price ціна
     * @param color колір
     * @param year рік випуску
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public Phone(Manufacturer manufacturer, String model, int memory, double price, Color color, int year) {
        setManufacturer(manufacturer);
        setModel(model);
        setMemory(memory);
        setPrice(price);
        setColor(color);
        setYear(year);
        count++;
    }

    /**
     * Створює копію телефону.
     *
     * @param other телефон для копіювання
     * @throws IllegalArgumentException якщо телефон дорівнює null
     */
    public Phone(Phone other) {
        if (other == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        setManufacturer(other.manufacturer);
        setModel(other.model);
        setMemory(other.memory);
        setPrice(other.price);
        setColor(other.color);
        setYear(other.year);
        count++;
    }

    /**
     * Повертає кількість створених телефонів.
     *
     * @return кількість створених телефонів
     */
    public static int getCount() {
        return count;
    }

    /**
     * Повертає виробника.
     *
     * @return виробник
     */
    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    /**
     * Встановлює виробника.
     *
     * @param manufacturer виробник
     * @throws IllegalArgumentException якщо виробник дорівнює null
     */
    public void setManufacturer(Manufacturer manufacturer) {
        if (manufacturer == null) {
            throw new IllegalArgumentException("Manufacturer cannot be null");
        }
        this.manufacturer = manufacturer;
    }

    /**
     * Повертає модель.
     *
     * @return модель
     */
    public String getModel() {
        return model;
    }

    /**
     * Встановлює модель.
     *
     * @param model модель
     * @throws IllegalArgumentException якщо значення порожнє
     */
    public void setModel(String model) {
        this.model = requireText(model, "Model");
    }

    /**
     * Повертає обсяг пам'яті в ГБ.
     *
     * @return обсяг пам'яті в ГБ
     */
    public int getMemory() {
        return memory;
    }

    /**
     * Встановлює обсяг пам'яті в ГБ.
     *
     * @param memory обсяг пам'яті в ГБ
     * @throws IllegalArgumentException якщо значення не додатне
     */
    public void setMemory(int memory) {
        if (memory <= 0) {
            throw new IllegalArgumentException("Memory must be positive");
        }
        this.memory = memory;
    }

    /**
     * Повертає ціна.
     *
     * @return ціна
     */
    public double getPrice() {
        return price;
    }

    /**
     * Встановлює ціна.
     *
     * @param price ціна
     * @throws IllegalArgumentException якщо значення не є додатним числом
     */
    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be a positive number");
        }
        this.price = price;
    }

    /**
     * Повертає колір.
     *
     * @return колір
     */
    public Color getColor() {
        return color;
    }

    /**
     * Встановлює колір.
     *
     * @param color колір
     * @throws IllegalArgumentException якщо колір дорівнює null
     */
    public void setColor(Color color) {
        if (color == null) {
            throw new IllegalArgumentException("Color cannot be null");
        }
        this.color = color;
    }

    /**
     * Повертає рік випуску.
     *
     * @return рік випуску
     */
    public int getYear() {
        return year;
    }

    /**
     * Встановлює рік випуску.
     *
     * @param year рік випуску
     * @throws IllegalArgumentException якщо рік поза допустимими межами
     */
    public void setYear(int year) {
        if (year < MIN_YEAR || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Year must be between " + MIN_YEAR + " and the current year");
        }
        this.year = year;
    }

    /**
     * Перевіряє, що текст не порожній.
     *
     * @param value текст
     * @param name назва поля
     * @return текст без пробілів по краях
     * @throws IllegalArgumentException якщо текст порожній
     */
    static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " cannot be empty");
        }
        return value.trim();
    }

    /**
     * Повертає рядкове подання телефону.
     *
     * @return опис телефону
     */
    @Override
    public String toString() {
        return "Phone{manufacturer=" + manufacturer + ", model='" + model
                + "', memory=" + memory + "GB, price=" + price
                + ", color=" + color + ", year=" + year + "}";
    }

    /**
     * Порівнює телефони за всіма полями.
     *
     * @param o інший об'єкт
     * @return true, якщо телефони однакові
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Phone)) return false;
        Phone phone = (Phone) o;
        return memory == phone.memory
                && year == phone.year
                && Double.compare(price, phone.price) == 0
                && Objects.equals(manufacturer, phone.manufacturer)
                && Objects.equals(model, phone.model)
                && color == phone.color;
    }

    /**
     * Обчислює хеш за всіма полями.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(manufacturer, model, memory, price, color, year);
    }
}
