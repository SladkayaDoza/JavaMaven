package com.arraylist;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;

/** Збереження телефонів у базі даних. */
public class DatabaseManager {
    private static final String INSERT = "INSERT INTO phones (type, brand, model, memory, price, color, year, "
            + "os, ppi, buttons, folded, refresh_rate, game_mode) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private final String url;
    private final String user;
    private final String password;

    /**
     * Зчитує параметри підключення з конфігураційного файлу.
     *
     * @param configPath шлях до файлу з db.url, db.user і db.password
     * @throws IOException якщо не вдалося прочитати файл
     * @throws IllegalArgumentException якщо шлях порожній або db.url не задано
     */
    public DatabaseManager(String configPath) throws IOException {
        if (configPath == null || configPath.isBlank()) {
            throw new IllegalArgumentException("Config path cannot be empty");
        }
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(Path.of(configPath))) {
            properties.load(reader);
        }
        url = properties.getProperty("db.url", "").trim();
        if (url.isEmpty()) {
            throw new IllegalArgumentException("db.url is not set");
        }
        user = properties.getProperty("db.user", "");
        password = properties.getProperty("db.password", "");
    }

    /**
     * Додає телефон у таблицю phones.
     *
     * @param phone телефон
     * @throws SQLException якщо не вдалося підключитися або виконати запит
     * @throws IllegalArgumentException якщо телефон дорівнює null
     */
    public void insert(Phone phone) throws SQLException {
        if (phone == null) {
            throw new IllegalArgumentException("Phone cannot be null");
        }
        String os = null;
        Integer ppi = null;
        Integer buttons = null;
        Boolean folded = null;
        Integer refreshRate = null;
        Boolean gameMode = null;
        if (phone instanceof SmartPhone smartPhone) {
            os = smartPhone.getOs();
            ppi = smartPhone.getPpi();
        }
        if (phone instanceof KeypadPhone keypadPhone) {
            buttons = keypadPhone.getButtons();
        }
        if (phone instanceof FoldablePhone foldablePhone) {
            folded = foldablePhone.isFolded();
        }
        if (phone instanceof GamingPhone gamingPhone) {
            refreshRate = gamingPhone.getRefreshRate();
            gameMode = gamingPhone.isGameMode();
        }
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement(INSERT)) {
            statement.setString(1, phone.getClass().getSimpleName());
            statement.setString(2, phone.getBrand());
            statement.setString(3, phone.getModel());
            statement.setInt(4, phone.getMemory());
            statement.setDouble(5, phone.getPrice());
            statement.setString(6, phone.getColor().name());
            statement.setInt(7, phone.getYear());
            statement.setObject(8, os);
            statement.setObject(9, ppi);
            statement.setObject(10, buttons);
            statement.setObject(11, folded);
            statement.setObject(12, refreshRate);
            statement.setObject(13, gameMode);
            statement.executeUpdate();
        }
    }
}
