# Research

## Decision: Node.js 26.13.0

**Rationale:** На поточній машині доступна Node.js 26.13.0, ця лінійка є актуальною
стабільною версією для створення нового Node.js-застосунку.

**Alternatives considered:** Node.js 24 LTS; вона сумісна зі вибраними пакетами,
але за поточної дати Node.js 26 вже доступна як актуальна стабільна лінійка.

## Decision: npm 11.20.0

**Rationale:** npm 11 є сучасним менеджером пакетів Node.js і задовольняє вимогу конституції
керувати залежностями та npm-сценаріями. Версія перевірена локально.

**Alternatives considered:** yarn і pnpm відхилено; конституція вимагає npm.

## Decision: TypeScript 7.0.2

**Rationale:** Актуальна стабільна версія з підтримкою суворого режиму компіляції
й Node.js-сумісних конфігурацій. `@types/node` обирається версії 26.6.12.

**Alternatives considered:** TypeScript 5.x відхилено через непотрібне закріплення
за старою гілкою, коли актуальна стабільна 7.0 доступна в реєстрі.

## Decision: Express 5.3.0

**Rationale:** Express є обраним конституцією локальним вебфреймворком.
Мінімальна конфігурація підтримує JSON-маршрути та статичні файли.

**Alternatives considered:** Javalin не є TypeScript-технологією й замінюється Express;
Fastify не обрано конституцією.

## Decision: Static files under public/

**Rationale:** Express приймає каталог через `express.static(publicDirectory)`.
Для Java-поведінки зберігаються назви `index.html`, `script.js` і `style.css`,
але їхні місця змінюються з `src/main/resources/public` на кореневий `public/`.

**Alternatives considered:** `src/public` або вбудований шаблонний рендерер були б
додатковою складністю для статичних HTML/CSS/JS; `public/` є найпростішим варіантом.

## Decision: better-sqlite3 13.2.0

**Rationale:** better-sqlite3 замінює sqlite-jdbc і дає локальний синхронний API Node.js.
SQL розташовується тільки в `SqliteVisitPersistenceService`.

**Alternatives considered:** node-sqlite3 відхилено через колбекний API;
SQLite через сервер відхилено конституцією.

## Decision: Vitest 5.1.2 + Supertest 7.3.2

**Rationale:** Vitest нативно працює з TypeScript і замінює JUnit.
Supertest перевіряє реальний Express-маршрут без запуску окремого зовнішнього сервера.

**Alternatives considered:** Jest має більшу конфігураційну складність для поточного
навчального застосунку. Ручні перевірки доповнюють автоматичні, а не замінюють їх.

## Supporting development packages

- `@types/node`: 26.6.12
- `@types/express`: 5.0.6
- `@types/better-sqlite3`: 9.6.0
- `@types/supertest`: 7.2.1
- `tsx`: 4.23.15

## Decision: Manual dependency composition

**Rationale:** Конструктори явно передають `VisitPersistenceService`, модель та вигляд.
Окрема `composition.ts` створює SQLite-сервіс, Membership, контролер і Express-сервер.

**Alternatives considered:** Google Guice не переноситься у Node.js; DI-контейнер
не додається, щоб не порушувати принцип мінімальної складності.

## Decision: Test and runtime database paths

**Rationale:** Vitest використовує окрему тимчасову SQLite-базу для кожної перевірки
або ізольованого набору. Ручний запуск використовує постійний локальний файл.

**Alternatives considered:** Використання однієї бази для тестів відхилено через ризик
залежності перевірок від порядку виконання.
