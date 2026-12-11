# Контракт консольного запуску

## Збирання

Команда з кореня репозиторію:

```text
mvn clean test
mvn package
```

## Запуск

```text
java -jar target/sportsclub.jar
```

Альтернативний exec-запуск через Maven:

```text
mvn exec:java -Dexec.mainClass=club.SportsClubDemo
```

## Вихідні артефакти

- `target/sportsclub.db` — локальна SQLite-база.
- `target/visits.html` — статична HTML-таблиця.

## Таблиця HTML

Поля у першому рядку заголовків мають бути `visitId` і `visitDate`.
Рядки сортуються за `visitId` у зростаючому порядку.
При порожній таблиці показується текст «Немає збережених відвідувань».
