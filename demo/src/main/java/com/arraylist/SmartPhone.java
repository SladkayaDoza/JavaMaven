package com.arraylist;

/** Смартфон. */
public class SmartPhone extends Phone {
    private String os;
    private int ppi;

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
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public SmartPhone(String brand, String model, int memory, double price, Color color, int year, String os, int ppi) {
        super(brand, model, memory, price, color, year);
        setOs(os);
        setPpi(ppi);
    }

    /**
     * Створює копію об'єкта з новим UUID.
     *
     * @param other об'єкт для копіювання
     * @throws IllegalArgumentException якщо об'єкт дорівнює null
     */
    public SmartPhone(SmartPhone other) {
        super(other);
        setOs(other.os);
        setPpi(other.ppi);
    }

    /**
     * Повертає операційну систему.
     *
     * @return операційна система
     */
    public String getOs() {
        return os;
    }

    /**
     * Встановлює операційну систему.
     *
     * @param os операційна система
     * @throws InvalidFieldValueException якщо значення порожнє
     */
    public void setOs(String os) {
        this.os = requireText(os, "OS");
    }

    /**
     * Повертає щільність пікселів.
     *
     * @return щільність пікселів
     */
    public int getPpi() {
        return ppi;
    }

    /**
     * Встановлює щільність пікселів.
     *
     * @param ppi щільність пікселів
     * @throws InvalidFieldValueException якщо значення не додатне
     */
    public void setPpi(int ppi) {
        if (ppi <= 0) {
            throw new InvalidFieldValueException("PPI must be positive");
        }
        this.ppi = ppi;
    }

    /**
     * Повертає рядок для запису у файл.
     *
     * @return тип і значення полів через роздільник
     */
    @Override
    public String toFileString() {
        return super.toFileString() + SEPARATOR + os + SEPARATOR + ppi;
    }

    /**
     * Створює копію об'єкта з новим UUID.
     *
     * @return копія
     */
    @Override
    public SmartPhone copy() {
        return new SmartPhone(this);
    }

    /**
     * Повертає рядкове подання об'єкта.
     *
     * @return опис об'єкта
     */
    @Override
    public String toString() {
        return "SmartPhone{" + super.toString() + ", os='" + os + "', ppi=" + ppi + "}";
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
        SmartPhone other = (SmartPhone) o;
        return ppi == other.ppi && os.equals(other.os);
    }
}
