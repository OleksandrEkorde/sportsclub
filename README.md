# Вебзастосунок спортивного клубу

Навчальний Java-проєкт предметної області «Спортивний клуб» надає локальний MVC-вебінтерфейс
для перегляду й зміни відвідувань `Visit`, збережених у SQLite.

## Архітектура

- Модель: `Membership`, `Visit` і `VisitPersistenceService`. `Membership` перевіряє предметні правила,
  а SQL знаходиться лише в `SqliteVisitPersistenceService`.
- Контролер: `sportsclubController` отримує значення запиту і координує виклики моделі.
- Вигляд: `sportsclubWebView` перетворює предметний результат у код HTTP і українське JSON-повідомлення.
- Інфраструктура: `WebServer`, `JavalinWebServer`, SQLite-реалізація і модуль Google Guice.

## Вимоги

- JDK 21
- Maven 3.9 або новішої версії
- Консоль у корені репозиторію

## Компіляція

```text
mvn clean package
```

## Запуск

```text
mvn clean package
mvn exec:java '-Dexec.mainClass=club.SportsClubDemo'
```

Відкрити `http://localhost:8080/`. Сервер зупиняється комбінацією Ctrl+C.

Статичні файли: `src/main/resources/public/index.html`, `script.js`, `style.css`.
Стиль вебсторінки: **Темний**. Сторінка не використовує зовнішні CSS- або JavaScript-бібліотеки.

## Маршрути

| Метод | Маршрут | Опис |
|---|---|---|
| GET | `/api/sportsclub` | Отримати всі відвідування |
| POST | `/api/sportsclub` | Додати відвідування |
| PUT | `/api/sportsclub/{id}` | Виправити `visitDate` за незмінним `visitId` |
| DELETE | `/api/sportsclub/{id}` | Видалити відвідування |

## Правила перевірки

- `visitId` і `visitDate` обов'язкові.
- `visitId` не повторюється.
- Виправлення або видалення невідомого `visitId` повертає відмову 404.
- Додавання, виправлення й видалення заборонені для неактивного `Membership`
  і повертають відмову 409.
- Некоректні дані повертають відмову 400.

## Збереження

- SQLite-база: `target/sportsclub.db`
- SQL-запити: лише в `club/persistence/SqliteVisitPersistenceService`
