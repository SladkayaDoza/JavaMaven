# JavaMaven

Практичні роботи №4–№15 з Java. Варіант 3: магазин телефонів.

## Класи

- `Phone` — абстрактний базовий клас, реалізує `Comparable` (порівняння за ціною).
- `KeypadPhone`, `SmartPhone` — нащадки `Phone`.
- `FoldablePhone`, `GamingPhone` — нащадки `SmartPhone`.
- `Color` — перерахування кольорів.
- `Store`, `StoreItem` — магазин і товар (телефон з кількістю).
- `PhoneFile` — читання та запис `input.txt`.
- `PhoneDriver` — консольне меню: пошук, створення, виведення, сортування.

## Збірка та запуск

Команди виконуються в папці `demo`:

```bash
mvn clean compile
java -cp target/classes com.arraylist.PhoneDriver
```

Тести:

```bash
mvn test
```

## Формат input.txt

Один товар на рядок, поля через `;`: кількість, тип, потім поля телефону.

```
5;SmartPhone;Apple;iPhone 15;128;39999.0;BLACK;2023;iOS;460
```
