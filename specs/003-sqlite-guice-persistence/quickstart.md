# Quickstart: перевірка SQLite і HTML

## Передумови

- JDK 21.
- Maven 3.9.x у змінній `PATH`.
- Корінь репозиторію — поточний каталог.

Перевірка інструментів:

```text
java -version
mvn -version
```

## Збирання й запуск

```text
mvn clean package
mvn exec:java -Dexec.mainClass=club.SportsClubDemo
```

## Перевірка БД

Після запуску існують:

- `target/sportsclub.db`
- `target/visits.html`

Базу перевіряють через сумісний SQLite-клієнт запитом:

```sql
SELECT visitId, visitDate FROM visits ORDER BY visitId;
```

## Перевірка повторного запуску

1. Запустити застосунок один раз і записати кількість рядків.
2. Запустити застосунок ще раз.
3. Перевірити, що кількість рядків збільшилася без видалення попередніх рядків.
4. Відкрити `target/visits.html` і перевірити наявність стовпців `visitId`, `visitDate`
   та зростаюче сортування за `visitId`.
