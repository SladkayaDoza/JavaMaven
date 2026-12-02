package com.arraylist;

import java.util.Objects;

/** Виробник телефону. */
public class Manufacturer {
    private String name;
    private String country;

    /**
     * Створює виробника.
     *
     * @param name назва
     * @param country країна
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public Manufacturer(String name, String country) {
        setName(name);
        setCountry(country);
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
     * @throws IllegalArgumentException якщо значення порожнє
     */
    public void setName(String name) {
        this.name = Phone.requireText(name, "Manufacturer name");
    }

    /**
     * Повертає країну.
     *
     * @return країна
     */
    public String getCountry() {
        return country;
    }

    /**
     * Встановлює країну.
     *
     * @param country країна
     * @throws IllegalArgumentException якщо значення порожнє
     */
    public void setCountry(String country) {
        this.country = Phone.requireText(country, "Country");
    }

    /**
     * Повертає рядкове подання виробника.
     *
     * @return опис виробника
     */
    @Override
    public String toString() {
        return name + " (" + country + ")";
    }

    /**
     * Порівнює виробників за всіма полями.
     *
     * @param o інший об'єкт
     * @return true, якщо виробники однакові
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Manufacturer)) return false;
        Manufacturer other = (Manufacturer) o;
        return name.equals(other.name) && country.equals(other.country);
    }

    /**
     * Обчислює хеш за всіма полями.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, country);
    }
}
