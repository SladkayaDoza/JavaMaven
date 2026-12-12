# JavaMaven

Практичні роботи №4–№15 з Java. Варіант 3: магазин телефонів.

## Класи

- `Phone` — абстрактний базовий клас, реалізує `Comparable` (порівняння за ціною).
- `KeypadPhone`, `SmartPhone` — нащадки `Phone`.
- `FoldablePhone`, `GamingPhone` — нащадки `SmartPhone`.
- `Color` — перерахування кольорів.
- `Store`, `StoreItem` — магазин і товар (телефон з кількістю).
- `PhoneFile` — читання та запис `input.txt`.
- `Identifiable` — інтерфейс з `getUuid()`, його реалізує `Phone`.
- `PhoneDriver` — консольне меню: пошук (зокрема за UUID), створення, виведення, сортування.
- `MainApp` — JavaFX GUI.

## Збірка та запуск

Команди виконуються в папці `demo`:

```bash
mvn clean compile
java -cp target/classes com.arraylist.PhoneDriver
```

Графічний інтерфейс (JavaFX): додавання телефонів, список з UUID, пошук за UUID:

```bash
mvn javafx:run
```

Тести:

```bash
mvn test
```

## Формат input.txt

Один товар на рядок, поля через `;`: кількість, тип, поля телефону, UUID.

```
5;SmartPhone;Apple;iPhone 15;128;39999.0;BLACK;2023;iOS;460;90535521-9fa9-41f7-a437-318eb86b437c
```
