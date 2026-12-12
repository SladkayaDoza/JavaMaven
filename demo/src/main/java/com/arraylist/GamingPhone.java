package com.arraylist;

/** Ігровий смартфон. */
public class GamingPhone extends SmartPhone {
    private int refreshRate;
    private boolean gameMode;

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
     * @param refreshRate частота оновлення екрана в Гц
     * @param gameMode чи увімкнено ігровий режим
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public GamingPhone(String brand, String model, int memory, double price, Color color, int year,
                       String os, int ppi, int refreshRate, boolean gameMode) {
        super(brand, model, memory, price, color, year, os, ppi);
        setRefreshRate(refreshRate);
        this.gameMode = gameMode;
    }

    /**
     * Створює копію об'єкта з новим UUID.
     *
     * @param other об'єкт для копіювання
     * @throws IllegalArgumentException якщо об'єкт дорівнює null
     */
    public GamingPhone(GamingPhone other) {
        super(other);
        setRefreshRate(other.refreshRate);
        gameMode = other.gameMode;
    }

    /**
     * Повертає частоту оновлення екрана.
     *
     * @return частота оновлення екрана в Гц
     */
    public int getRefreshRate() {
        return refreshRate;
    }

    /**
     * Встановлює частоту оновлення екрана.
     *
     * @param refreshRate частота оновлення екрана в Гц
     * @throws InvalidFieldValueException якщо значення не додатне
     */
    public void setRefreshRate(int refreshRate) {
        if (refreshRate <= 0) {
            throw new InvalidFieldValueException("Refresh rate must be positive");
        }
        this.refreshRate = refreshRate;
    }

    /**
     * Перевіряє, чи увімкнено ігровий режим.
     *
     * @return true, якщо ігровий режим увімкнено
     */
    public boolean isGameMode() {
        return gameMode;
    }

    /** Перемикає ігровий режим. */
    public void toggleGameMode() {
        gameMode = !gameMode;
    }

    /**
     * Повертає рядок для запису у файл.
     *
     * @return тип і значення полів через роздільник
     */
    @Override
    public String toFileString() {
        return super.toFileString() + SEPARATOR + refreshRate + SEPARATOR + gameMode;
    }

    /**
     * Створює копію об'єкта з новим UUID.
     *
     * @return копія
     */
    @Override
    public GamingPhone copy() {
        return new GamingPhone(this);
    }

    /**
     * Повертає рядкове подання об'єкта.
     *
     * @return опис об'єкта
     */
    @Override
    public String toString() {
        return "GamingPhone{" + super.toString() + ", refreshRate=" + refreshRate + "Hz, gameMode=" + gameMode + "}";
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
        GamingPhone other = (GamingPhone) o;
        return refreshRate == other.refreshRate && gameMode == other.gameMode;
    }
}
