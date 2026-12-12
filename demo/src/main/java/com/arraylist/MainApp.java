package com.arraylist;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

/** Графічний інтерфейс для додавання телефонів і пошуку за UUID. */
public class MainApp extends Application {
    private static final String KEYPAD = "Keypad phone";
    private static final String SMART = "Smartphone";
    private static final String FOLDABLE = "Foldable phone";
    private static final String GAMING = "Gaming phone";

    private final Store store = new Store("Phone Store");

    private final ComboBox<String> type = new ComboBox<>();
    private final TextField brand = new TextField();
    private final TextField model = new TextField();
    private final TextField memory = new TextField();
    private final TextField price = new TextField();
    private final ComboBox<Color> color = new ComboBox<>();
    private final TextField year = new TextField();
    private final TextField quantity = new TextField("1");
    private final TextField buttons = new TextField();
    private final TextField os = new TextField();
    private final TextField ppi = new TextField();
    private final CheckBox folded = new CheckBox("Folded");
    private final TextField refreshRate = new TextField();
    private final CheckBox gameMode = new CheckBox("Game mode");
    private final Label status = new Label();

    private final TextArea list = new TextArea();
    private final TextField uuid = new TextField();
    private final TextArea details = new TextArea();

    /**
     * Запускає графічний інтерфейс.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Будує вікно, зчитує input.txt і показує телефони.
     *
     * @param stage головне вікно
     */
    @Override
    public void start(Stage stage) {
        try {
            new PhoneFile("input.txt").load(store);
        } catch (IOException e) {
            status.setText("Cannot read input.txt: " + e.getMessage());
        }

        type.getItems().addAll(KEYPAD, SMART, FOLDABLE, GAMING);
        type.setValue(KEYPAD);
        type.setOnAction(e -> updateFields());
        color.getItems().addAll(Color.values());
        color.setValue(Color.BLACK);
        updateFields();

        Button add = new Button("Add");
        add.setOnAction(e -> addPhone());
        Button find = new Button("Find");
        find.setOnAction(e -> findPhone());

        list.setEditable(false);
        details.setEditable(false);
        details.setWrapText(true);
        details.setPrefRowCount(4);
        uuid.setPromptText("UUID");
        HBox.setHgrow(uuid, Priority.ALWAYS);
        VBox.setVgrow(list, Priority.ALWAYS);
        status.setWrapText(true);

        VBox right = new VBox(8, new Label("Phones"), list,
                new Label("Search by UUID"), new HBox(8, uuid, find), details);
        BorderPane root = new BorderPane(right, null, null, null, createForm(add));
        root.setPadding(new Insets(10));
        BorderPane.setMargin(right, new Insets(0, 0, 0, 10));

        refreshList();
        stage.setTitle("Phone Store");
        stage.setScene(new Scene(root, 1000, 560));
        stage.show();
    }

    /**
     * Створює форму для введення телефону.
     *
     * @param add кнопка додавання
     * @return форма
     */
    private GridPane createForm(Button add) {
        GridPane form = new GridPane();
        form.setHgap(8);
        form.setVgap(6);
        form.setPrefWidth(320);
        int row = 0;
        form.addRow(row++, new Label("Type"), type);
        form.addRow(row++, new Label("Brand"), brand);
        form.addRow(row++, new Label("Model"), model);
        form.addRow(row++, new Label("Memory (GB)"), memory);
        form.addRow(row++, new Label("Price"), price);
        form.addRow(row++, new Label("Color"), color);
        form.addRow(row++, new Label("Year"), year);
        form.addRow(row++, new Label("Quantity"), quantity);
        form.addRow(row++, new Label("Buttons"), buttons);
        form.addRow(row++, new Label("OS"), os);
        form.addRow(row++, new Label("PPI"), ppi);
        form.addRow(row++, new Label("Refresh rate (Hz)"), refreshRate);
        form.add(folded, 1, row++);
        form.add(gameMode, 1, row++);
        form.add(add, 1, row++);
        form.add(status, 0, row, 2, 1);
        return form;
    }

    /** Вмикає лише поля, потрібні для вибраного типу. */
    private void updateFields() {
        String selected = type.getValue();
        boolean smart = !KEYPAD.equals(selected);
        buttons.setDisable(smart);
        os.setDisable(!smart);
        ppi.setDisable(!smart);
        folded.setDisable(!FOLDABLE.equals(selected));
        refreshRate.setDisable(!GAMING.equals(selected));
        gameMode.setDisable(!GAMING.equals(selected));
    }

    /** Створює телефон із форми та додає його в магазин. */
    private void addPhone() {
        try {
            Phone phone = createPhone();
            store.addNewPhone(phone, Integer.parseInt(quantity.getText().trim()));
            refreshList();
            status.setText("Added. UUID: " + phone.getUuid());
        } catch (NumberFormatException e) {
            status.setText("Error: enter whole numbers in Memory, Year, Quantity and other number fields, "
                    + "and a number in Price.");
        } catch (IllegalArgumentException e) {
            status.setText("Error: " + e.getMessage());
        }
    }

    /**
     * Створює телефон вибраного типу з даних форми.
     *
     * @return телефон
     * @throws IllegalArgumentException якщо дані некоректні
     */
    private Phone createPhone() {
        String b = brand.getText();
        String m = model.getText();
        int mem = Integer.parseInt(memory.getText().trim());
        double p = Double.parseDouble(price.getText().trim().replace(',', '.'));
        Color c = color.getValue();
        int y = Integer.parseInt(year.getText().trim());
        return switch (type.getValue()) {
            case KEYPAD -> new KeypadPhone(b, m, mem, p, c, y, Integer.parseInt(buttons.getText().trim()));
            case SMART -> new SmartPhone(b, m, mem, p, c, y, os.getText(), Integer.parseInt(ppi.getText().trim()));
            case FOLDABLE -> new FoldablePhone(b, m, mem, p, c, y, os.getText(),
                    Integer.parseInt(ppi.getText().trim()), folded.isSelected());
            default -> new GamingPhone(b, m, mem, p, c, y, os.getText(), Integer.parseInt(ppi.getText().trim()),
                    Integer.parseInt(refreshRate.getText().trim()), gameMode.isSelected());
        };
    }

    /** Показує скорочений список телефонів з UUID. */
    private void refreshList() {
        StringBuilder text = new StringBuilder();
        for (StoreItem item : store.getItems()) {
            Phone phone = item.getPhone();
            text.append(phone.getClass().getSimpleName()).append(": ")
                    .append(phone.getBrand()).append(' ').append(phone.getModel())
                    .append(" | UUID: ").append(phone.getUuid()).append('\n');
        }
        list.setText(text.length() == 0 ? "No phones." : text.toString());
    }

    /** Шукає телефон за UUID із поля пошуку та показує повну інформацію. */
    private void findPhone() {
        try {
            StoreItem item = store.findByUuid(Identifiable.parseUuid(uuid.getText()));
            details.setText(item == null ? "Not found." : item.toString());
        } catch (IllegalArgumentException e) {
            details.setText("Error: " + e.getMessage());
        }
    }
}
