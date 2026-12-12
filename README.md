# Вебзастосунок спортивного клубу

Навчальний TypeScript-проєкт предметної області «Спортивний клуб» надає локальний MVC-вебінтерфейс
для перегляду й зміни відвідувань `Visit`, збережених у SQLite.

## Архітектура

- Модель: `Membership`, `Visit` і `VisitService`. `Membership` перевіряє предметні правила,
  а SQL знаходиться лише в `SqliteVisitPersistenceService`.
- Контролер: `SportsclubController` отримує значення запиту і координує виклики моделі.
- Вигляд: `SportsclubWebView` перетворює предметний результат у код HTTP і JSON-повідомлення.
- Інфраструктура: `WebServer`, `ExpressWebServer` і SQLite-реалізація.

## Вимоги

- Node.js 26
- npm 11
- Консоль у корені репозиторію

## Компіляція

```text
npm.cmd install
npm.cmd run typecheck
```

## Запуск

```text
npm.cmd run dev
```

Відкрити `http://localhost:8080/`. Сервер зупиняється комбінацією Ctrl+C.

Статичні файли: `public/index.html`, `public/script.js`, `public/style.css`.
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

- SQLite-база: `data/sportsclub.sqlite`
- Тека `data/` і її локальні файли бази не комітяться до Git.
- Unit-, integration- і HTTP-тести використовують тимчасові SQLite-файли й не залежать від наявності локальної БД.
- SQL-запити: лише в `src/persistence/SqliteVisitPersistenceService.ts`
