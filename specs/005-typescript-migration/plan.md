# Implementation Plan: TypeScript Migration

**Branch**: `005-typescript-migration` | **Date**: 2026-12-12
**Spec**: [spec.md](./spec.md)

## Summary

Перенести поточну Java-поведінку спортивного клубу у TypeScript/Node.js,
зберігши предметні сценарії, MVC-межі, локальну SQLite-базу та чотири HTTP-маршрути.
Java-каталоги `src` і `pom.xml` переміщуються в `legacy-java` без зміни вмісту.

Реалізація базується на Node.js 26 LTS, TypeScript 7, Express 5, better-sqlite3,
Vitest 5 і npm 11. Статичні файли розміщуються в `public/` і віддаються Express
через `express.static`.

## Technical Context

**Language/Version**: TypeScript 7.0.2; Node.js 26.13.0

**Primary Dependencies**: Express 5.3.0, better-sqlite3 13.2.0,
Vitest 5.1.2, Supertest 7.3.2, tsx 4.23.15

**Storage**: локальний SQLite-файл для запуску; тимчасові ізольовані SQLite-файли для тестів

**Testing**: Vitest для unit/integration/HTTP-тестів; Supertest для перевірки Express-маршрутів

**Target Platform**: локальний Node.js-сервер на `http://localhost:8080`

**Project Type**: monolith web application: MVC-модель, контролер, вигляд і один Express-сервер

**Performance Goals**: локальні CRUD-операції завершуються без помітної затримки;
зміна даних не перетинає ініціативний поріг двох хвилин користувацького сценарію

**Constraints**: легітимна Java-версія в `legacy-java` доступна лише для читання;
ручна композиція залежностей замість контейнера; SQL лише в persistence-модулі;
жодних зовнішніх мережевих інтерфейсів у поточній задачі

**Scale/Scope**: навчальна локальна база; чотири маршрути; поточні сутності 002–004

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

- Мінімальна складність: PASS. Використовується один сервіс і мінімальний стек.
- Єдина відповідальність: PASS. Модель, контролер, вигляд і persistence розділені.
- Реальні операції: PASS. SQLite і Express обробляють реальні запити зміни.
- Локальний вебінтерфейс: PASS. npm, Express і порт 8080.
- Впровадження залежностей: PASS. Жодного DI-контейнера; явні конструктори й композиція.
- Мови й документація: PASS. Англійські імена; українська специфікація й пояснення.
- UML/документація: PASS. Наявні docs-файли залишаються канонічними джерелами.
- `legacy-java`: PASS. Код Java є джерелом поведінки й не змінюється.

No new principle or additional external framework is required.

**Post-design re-check:** PASS. Дизайн не додає принципових вимог поза конституцією;
розподіл MVC, ручна композиція залежностей, SQLite, Express, Vitest і структуру
`public/` узгоджено з чинною конституцією та уточненою специфікацією.

## Project Structure

### Documentation (this feature)

```text
specs/005-typescript-migration/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
└── contracts/
    └── sportsclub.openapi.yaml

docs/
├── class.mmd
├── sequence.mmd
├── state.mmd
├── component.puml
└── crc.md

tests/
└── fixtures/
    └── java-parity/
        └── *.json
```

### Source Code (repository root)

```text
legacy-java/
├── src/
└── pom.xml

public/
├── index.html
├── script.js
└── style.css

src/
├── domain/
│   ├── ClubParticipant.ts
│   ├── ClubMember.ts
│   ├── Instructor.ts
│   ├── Administrator.ts
│   ├── Membership.ts
│   ├── Visit.ts
│   ├── VisitService.ts
│   ├── OperationResult.ts
│   ├── AccessControlSystem.ts
│   ├── TrainingSession.ts
│   ├── IClassSchedule.ts
│   └── Hall.ts
├── controller/
│   └── sportsclubController.ts
├── view/
│   └── sportsclubWebView.ts
├── persistence/
│   ├── VisitPersistenceService.ts
│   └── SqliteVisitPersistenceService.ts
├── infrastructure/
│   ├── WebServer.ts
│   └── ExpressWebServer.ts
├── app/
│   └── composition.ts
└── server.ts

tests/
├── unit/
├── integration/
└── http/

package.json
tsconfig.json
vitest.config.ts
```

**Structure Decision**: Один локальний Node.js-вебпроєкт. Каталог `public/`
є стандартним місцем Express для статичних файлів; `legacy-java/` зберігає вихідний
Java-проєкт; SQL ізольовано в persistence-модулі.

## Complexity Tracking

Порушень конституції немає. Таблиця не потрібна.
