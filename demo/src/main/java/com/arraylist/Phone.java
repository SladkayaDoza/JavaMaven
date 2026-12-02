package com.arraylist;

import java.time.Year;
import java.util.Objects;

public class Phone {
    private static final int MIN_YEAR = 1973;

    private String brand;
    private String model;
    private int memory;
    private double price;
    private String color;
    private int year;

    public Phone(String brand, String model, int memory, double price, String color, int year) {
        setBrand(brand);
        setModel(model);
        setMemory(memory);
        setPrice(price);
        setColor(color);
        setYear(year);
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = requireText(brand, "Brand");
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = requireText(model, "Model");
    }

    public int getMemory() {
        return memory;
    }

    public void setMemory(int memory) {
        if (memory <= 0) {
            throw new IllegalArgumentException("Memory must be positive");
        }
        this.memory = memory;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException("Price must be a positive number");
        }
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = requireText(color, "Color");
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < MIN_YEAR || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Year must be between " + MIN_YEAR + " and the current year");
        }
        this.year = year;
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " cannot be empty");
        }
        return value.trim();
    }

    @Override
    public String toString() {
        return "Phone{brand='" + brand + "', model='" + model
                + "', memory=" + memory + "GB, price=" + price
                + ", color='" + color + "', year=" + year + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Phone)) return false;
        Phone phone = (Phone) o;
        return memory == phone.memory
                && year == phone.year
                && Double.compare(price, phone.price) == 0
                && Objects.equals(brand, phone.brand)
                && Objects.equals(model, phone.model)
                && Objects.equals(color, phone.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, memory, price, color, year);
    }
}
