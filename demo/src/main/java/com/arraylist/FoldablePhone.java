package com.arraylist;

/** Складаний смартфон. */
public class FoldablePhone extends SmartPhone {
    private boolean folded;

    /**
     * Створює об'єкт.
     *
     * @param brand бренд
     * @param model модель
     * @param memory обсяг пам'яті в ГБ
     * @param price ціна
     * @param color колір
     * @param year рік випуску
     * @param os операційна система
     * @param ppi щільність пікселів
     * @param folded чи складений телефон
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public FoldablePhone(String brand, String model, int memory, double price, Color color, int year,
                         String os, int ppi, boolean folded) {
        super(brand, model, memory, price, color, year, os, ppi);
        this.folded = folded;
    }

    /**
     * Створює копію об'єкта з новим UUID.
     *
     * @param other об'єкт для копіювання
     * @throws IllegalArgumentException якщо об'єкт дорівнює null
     */
    public FoldablePhone(FoldablePhone other) {
        super(other);
        folded = other.folded;
    }

    /**
     * Перевіряє, чи складений телефон.
     *
     * @return true, якщо телефон складений
     */
    public boolean isFolded() {
        return folded;
    }

    /** Складає телефон. */
    public void fold() {
        folded = true;
    }

    /** Розкладає телефон. */
    public void unfold() {
        folded = false;
    }

    /**
     * Повертає рядок для запису у файл.
     *
     * @return тип і значення полів через роздільник
     */
    @Override
    public String toFileString() {
        return super.toFileString() + SEPARATOR + folded;
    }

    /**
     * Створює копію об'єкта з новим UUID.
     *
     * @return копія
     */
    @Override
    public FoldablePhone copy() {
        return new FoldablePhone(this);
    }

    /**
     * Повертає рядкове подання об'єкта.
     *
     * @return опис об'єкта
     */
    @Override
    public String toString() {
        return "FoldablePhone{" + super.toString() + ", folded=" + folded + "}";
    }

    /**
     * Порівнює об'єкти за всіма полями.
     *
     * @param o інший об'єкт
     * @return true, якщо об'єкти однакові
     */
    @Override
    public boolean equals(Object o) {
        return super.equals(o) && folded == ((FoldablePhone) o).folded;
    }
}
