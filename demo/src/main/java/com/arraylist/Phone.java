package com.arraylist;

import java.time.Year;
import java.util.Objects;
import java.util.UUID;

/** Базовий клас телефону з перевіркою коректності даних. */
public abstract class Phone implements Comparable<Phone>, Identifiable {
    /** Роздільник полів у файлі. */
    public static final String SEPARATOR = ";";
    private static final int MIN_YEAR = 1973;

    private UUID uuid = UUID.randomUUID();
    private String brand;
    private String model;
    private int memory;
    private double price;
    private Color color;
    private int year;

    /**
     * Створює телефон.
     *
     * @param brand бренд
     * @param model модель
     * @param memory обсяг пам'яті в ГБ
     * @param price ціна
     * @param color колір
     * @param year рік випуску
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public Phone(String brand, String model, int memory, double price, Color color, int year) {
        setBrand(brand);
        setModel(model);
        setMemory(memory);
        setPrice(price);
        setColor(color);
        setYear(year);
    }

    /**
     * Створює копію телефону.
     *
     * @param other телефон для копіювання
     * @throws IllegalArgumentException якщо телефон дорівнює null
     */
    protected Phone(Phone other) {
        if (other == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        setBrand(other.brand);
        setModel(other.model);
        setMemory(other.memory);
        setPrice(other.price);
        setColor(other.color);
        setYear(other.year);
    }

    /**
     * Повертає унікальний ідентифікатор.
     *
     * @return UUID телефону
     */
    @Override
    public UUID getUuid() {
        return uuid;
    }

    /**
     * Встановлює ідентифікатор, прочитаний з файлу.
     *
     * @param uuid UUID телефону
     * @throws InvalidFieldValueException якщо UUID дорівнює null
     */
    void setUuid(UUID uuid) {
        if (uuid == null) {
            throw new InvalidFieldValueException("UUID cannot be null");
        }
        this.uuid = uuid;
    }

    /**
     * Повертає бренд.
     *
     * @return бренд
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Встановлює бренд.
     *
     * @param brand бренд
     * @throws InvalidFieldValueException якщо значення порожнє
     */
    public void setBrand(String brand) {
        this.brand = requireText(brand, "Brand");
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
     * @throws InvalidFieldValueException якщо значення порожнє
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
     * @throws InvalidFieldValueException якщо значення не додатне
     */
    public void setMemory(int memory) {
        if (memory <= 0) {
            throw new InvalidFieldValueException("Memory must be positive");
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
     * @throws InvalidFieldValueException якщо значення не є додатним числом
     */
    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new InvalidFieldValueException("Price must be a positive number");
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
     * @throws InvalidFieldValueException якщо колір дорівнює null
     */
    public void setColor(Color color) {
        if (color == null) {
            throw new InvalidFieldValueException("Color cannot be null");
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
     * @throws InvalidFieldValueException якщо рік поза допустимими межами
     */
    public void setYear(int year) {
        if (year < MIN_YEAR || year > Year.now().getValue()) {
            throw new InvalidFieldValueException("Year must be between " + MIN_YEAR + " and the current year");
        }
        this.year = year;
    }

    /**
     * Перевіряє, що текст не порожній і не містить роздільника.
     *
     * @param value текст
     * @param name назва поля
     * @return текст без пробілів по краях
     * @throws InvalidFieldValueException якщо текст некоректний
     */
    protected static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new InvalidFieldValueException(name + " cannot be empty");
        }
        if (value.contains(SEPARATOR)) {
            throw new InvalidFieldValueException(name + " cannot contain " + SEPARATOR);
        }
        return value.trim();
    }

    /**
     * Повертає рядок для запису у файл.
     *
     * @return тип і значення полів через роздільник
     */
    public String toFileString() {
        return getClass().getSimpleName() + SEPARATOR + brand + SEPARATOR + model + SEPARATOR + memory
                + SEPARATOR + price + SEPARATOR + color + SEPARATOR + year;
    }

    /**
     * Порівнює телефони за ціною.
     *
     * @param other інший телефон
     * @return від'ємне число, нуль або додатне число, якщо цей телефон дешевший, такий самий за ціною або дорожчий
     * @throws IllegalArgumentException якщо телефон дорівнює null
     */
    @Override
    public int compareTo(Phone other) {
        if (other == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        return Double.compare(price, other.price);
    }

    /**
     * Створює копію телефону того самого типу з новим UUID.
     *
     * @return копія телефону
     */
    public abstract Phone copy();

    /**
     * Повертає рядкове подання телефону.
     *
     * @return опис телефону
     */
    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', model='" + model
                + "', memory=" + memory + "GB, price=" + price
                + ", color=" + color + ", year=" + year + ", uuid=" + uuid + "}";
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
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return memory == phone.memory
                && year == phone.year
                && Double.compare(price, phone.price) == 0
                && Objects.equals(brand, phone.brand)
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
        return Objects.hash(brand, model, memory, price, color, year);
    }
}
