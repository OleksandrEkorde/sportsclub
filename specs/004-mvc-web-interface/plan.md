# Implementation Plan: MVC-вебінтерфейс перегляду й зміни Visit

**Branch**: `mvc` | **Date**: 2026-12-12
| **Spec**: `specs/004-mvc-web-interface/spec.md`

**Input**: Feature specification from `/specs/004-mvc-web-interface/spec.md`

## Summary

Доповнити наявний Maven/Guice/SQLite-проєкт локальним Javalin-сервером на порту 8080.
Темна вебсторінка на чистому HTML, CSS і JavaScript надає читання, додавання,
виправлення й видалення `Visit`. `Membership` перевіряє предметні правила,
контролер координує запит і модель, вигляд формує HTTP-відповідь,
а реалізація Javalin містить лише маршрутизацію та JSON-перетворення.

## Technical Context

**Language/Version**: Java 21

**Primary Dependencies**: Maven, Google Guice 7.0.0, SQLite JDBC,
Javalin 6, Jackson `jackson-databind`, `slf4j-simple`

**Storage**: Локальний файл SQLite `target/sportsclub.db`, таблиця `visits`

**Testing**: Maven Surefire та JUnit 5

**Target Platform**: Локальний застосунок для Windows/Linux/macOS у веббраузері

**Project Type**: Java Maven-вебзастосунок зі статичними HTML/CSS/JavaScript-файлами

**Performance Goals**: Навчальний локальний сервіс; одна зміна або читання завершується
до 1 секунди при кількох десятках записів

**Constraints**: Порт 8080, без зовнішньої БД, без зовнішніх CSS/JS-бібліотек,
без авторизації і консольного введення даних

**Scale/Scope**: Сутність `Visit`, чотири API-маршрути, одна темна вебсторінка

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

- Мінімальна складність: обмежитись MVC-класами, одним Javalin-класом,
  доповненням існуючого сервісу й статичною сторінкою.
- Єдина відповідальність: модель перевіряє предметні правила, контролер координує,
  вигляд формує HTTP-відповідь, інфраструктура маршрутизує й перетворює JSON.
- Залежності: Javalin і JSON-бібліотеки лише в реалізації інтерфейсу вебсервера.
- Guice: прив'язки сервісу збереження й вебсервера зберігаються в модулі.
- SQLite: SQL лише в `SqliteVisitPersistenceService`; нових сервісів і таблиць немає.
- Вебсторінка: чистий HTML/CSS/JavaScript у `src/main/resources/public`;
  сторонні CSS/JS-бібліотеки не використовуються.
- Мовні вимоги: імена англійські, UI та пояснення українською.

Результат gate до досліджень: **pass**.

## Project Structure

### Documentation (this feature)

```text
specs/004-mvc-web-interface/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── visits-api.md
└── checklists/
    └── requirements.md
```

### Source Code (repository root)

```text
src/main/java/club/
├── Membership.java
├── Visit.java
├── sportsclubController.java
├── sportsclubWebView.java
├── SportsClubDemo.java
├── infrastructure/
│   ├── WebServer.java
│   └── JavalinWebServer.java
└── persistence/
    ├── VisitPersistenceService.java
    ├── SqliteVisitPersistenceService.java
    └── PersistenceModule.java

src/main/resources/public/
├── index.html
├── script.js
└── style.css

src/test/java/club/
└── MVC та API тестові класи
```

**Structure Decision**: Зберегти єдиний Maven-модуль і поточні предметні пакети.
Інфраструктурні класи Javalin і SQLite виділяються в окремі підпакети,
щоб межі MVC і інверсія залежностей залишались перевірюваними.

## Complexity Tracking

Порушень constitutional gates немає. Таблиця винятків не потрібна.

## Constitution Check після Phase 1

- MVC-межі залишились розділеними: предметні правила в моделі,
  HTTP-перетворення у вигляді, координування в контролері.
- Javalin і Jackson локалізовані в інфраструктурній реалізації вебсервера.
- SQLite-операції доповнюють існуючий сервіс; нових сервісів і таблиць немає.
- Статичні файли належать до ресурсів; бібліотеки не потрібні.
- Погоджені правила мають перевірювані HTTP-відповіді й не змішуються з виглядом.

Результат повторної перевірки: **pass**.
