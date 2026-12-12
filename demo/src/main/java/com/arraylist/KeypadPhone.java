package com.arraylist;

/** Кнопковий телефон. */
public class KeypadPhone extends Phone {
    private int buttons;

    /**
     * Створює об'єкт.
     *
     * @param brand бренд
     * @param model модель
     * @param memory обсяг пам'яті в ГБ
     * @param price ціна
     * @param color колір
     * @param year рік випуску
     * @param buttons кількість кнопок
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public KeypadPhone(String brand, String model, int memory, double price, Color color, int year, int buttons) {
        super(brand, model, memory, price, color, year);
        setButtons(buttons);
    }

    /**
     * Створює копію об'єкта з новим UUID.
     *
     * @param other об'єкт для копіювання
     * @throws IllegalArgumentException якщо об'єкт дорівнює null
     */
    public KeypadPhone(KeypadPhone other) {
        super(other);
        setButtons(other.buttons);
    }

    /**
     * Повертає кількість кнопок.
     *
     * @return кількість кнопок
     */
    public int getButtons() {
        return buttons;
    }

    /**
     * Встановлює кількість кнопок.
     *
     * @param buttons кількість кнопок
     * @throws InvalidFieldValueException якщо значення не додатне
     */
    public void setButtons(int buttons) {
        if (buttons <= 0) {
            throw new InvalidFieldValueException("Buttons must be positive");
        }
        this.buttons = buttons;
    }

    /**
     * Повертає рядок для запису у файл.
     *
     * @return тип і значення полів через роздільник
     */
    @Override
    public String toFileString() {
        return super.toFileString() + SEPARATOR + buttons;
    }

    /**
     * Створює копію об'єкта з новим UUID.
     *
     * @return копія
     */
    @Override
    public KeypadPhone copy() {
        return new KeypadPhone(this);
    }

    /**
     * Повертає рядкове подання об'єкта.
     *
     * @return опис об'єкта
     */
    @Override
    public String toString() {
        return "KeypadPhone{" + super.toString() + ", buttons=" + buttons + "}";
    }

    /**
     * Порівнює об'єкти за всіма полями.
     *
     * @param o інший об'єкт
     * @return true, якщо об'єкти однакові
     */
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        KeypadPhone other = (KeypadPhone) o;
        return buttons == other.buttons;
    }
}
