package com.arraylist;

/** Товар магазину: телефон і його кількість. */
public class StoreItem {
    private Phone phone;
    private int quantity;

    /**
     * Створює товар.
     *
     * @param phone телефон
     * @param quantity кількість
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public StoreItem(Phone phone, int quantity) {
        setPhone(phone);
        setQuantity(quantity);
    }

    /**
     * Повертає телефон.
     *
     * @return телефон
     */
    public Phone getPhone() {
        return phone;
    }

    /**
     * Встановлює телефон.
     *
     * @param phone телефон
     * @throws InvalidFieldValueException якщо телефон дорівнює null
     */
    public void setPhone(Phone phone) {
        if (phone == null) {
            throw new InvalidFieldValueException("Phone cannot be null");
        }
        this.phone = phone;
    }

    /**
     * Повертає кількість.
     *
     * @return кількість
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Встановлює кількість.
     *
     * @param quantity кількість
     * @throws InvalidFieldValueException якщо значення не додатне
     */
    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new InvalidFieldValueException("Quantity must be positive");
        }
        this.quantity = quantity;
    }

    /**
     * Повертає рядок для запису у файл.
     *
     * @return кількість, дані телефону та UUID через роздільник
     */
    public String toFileString() {
        return quantity + Phone.SEPARATOR + phone.toFileString() + Phone.SEPARATOR + phone.getUuid();
    }

    /**
     * Повертає рядкове подання товару.
     *
     * @return опис товару
     */
    @Override
    public String toString() {
        return phone + ", quantity=" + quantity;
    }
}
