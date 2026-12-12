# Tasks: TypeScript Migration

**Input**: Design documents from `/specs/005-typescript-migration/`

**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: Tests are included because the specification requires Vitest coverage for the transferred domain and HTTP behavior.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Preserve the Java source and initialize the TypeScript project.

- [X] T001 Перемістити вихідні каталоги `src/` та `pom.xml` до `legacy-java/` без змін умісту.
- [X] T002 Скопіювати статичні ресурси `src/main/resources/public/` із незмінного `legacy-java/` до `public/index.html`, `public/script.js` і `public/style.css`.
- [X] T003 Створити Node.js-проєкт із `package.json`, TypeScript, Express, better-sqlite3, Vitest, Supertest і npm-сценаріїми в корені проєкту.
- [X] T004 Налаштувати суворий TypeScript у `tsconfig.json` і конфігурацію компіляції для Node.js.
- [X] T005 Налаштувати Vitest і Supertest у `vitest.config.ts` та сценарії `test`, `test:http` і `test:integration` у `package.json`.
- [X] T006 Створити базову структуру каталогів `src/domain/`, `src/controller/`, `src/view/`, `src/persistence/`, `src/infrastructure/`, `src/app/`, `tests/unit/`, `tests/integration/`, `tests/http/` і `public/`.
- [X] T007 Налаштувати команди `typecheck`, `dev` і `start` у `package.json` для суворої перевірки та запуску локального застосунку.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented.

**⚠️ CRITICAL**: No user story work can begin until this phase is complete.

- [X] T008 Створити предметну сутність `Visit` з валідними `visitId` і `visitDate` в `src/domain/Visit.ts`.
- [X] T009 Створити предметну сутність `Membership` з активним і неактивним станами в `src/domain/Membership.ts`.
- [X] T010 Створити контракт збереження відвідувань `VisitPersistenceService` у `src/persistence/VisitPersistenceService.ts`.
- [X] T011 Створити реалізацію SQLite-сховища `SqliteVisitPersistenceService` у `src/persistence/SqliteVisitPersistenceService.ts`.
- [X] T012 Реалізувати окреме визначення шляху тимчасової SQLite-бази для тестів і постійного шляху ручного запуску в `src/persistence/SqliteVisitPersistenceService.ts`.
- [X] T013 Створити предметну модель контролю активності `AccessControlSystem` у `src/domain/AccessControlSystem.ts`.
- [X] T014 Створити інтерфейс вебсервера `WebServer` у `src/infrastructure/WebServer.ts`.
- [X] T015 Створити реалізацію Express-сервера `ExpressWebServer` у `src/infrastructure/ExpressWebServer.ts`.
- [X] T016 Створити точку ручної композиції залежностей у `src/app/composition.ts`.
- [X] T017 Створити точку запуску сервера у `src/server.ts`.
- [X] T018 Створити спільні результати предметних операцій і HTTP-незалежні відмови у `src/domain/OperationResult.ts`.
- [X] T019 Налаштувати автоматичне створення локальної SQLite-бази та порожньої таблиці під час першого запуску в `src/persistence/SqliteVisitPersistenceService.ts`.

**Checkpoint**: Foundation ready - user story implementation can now begin in parallel.

---

## Phase 3: User Story 1 - Перегляд і повне керування відвідуваннями (Priority: P1) 🎯 MVP

**Goal**: Користувач переглядає порожній або непорожній список, додає, виправляє та видаляє відвідування через локальний Express-застосунок.

**Independent Test**: Запустити чисту тимчасову базу, перевірити порожній `GET`, створити валідне відвідування, виправити дату з незмінним ідентифікатором, видалити запис і підтвердити оновлений стан.

### Tests for User Story 1

- [X] T020 [P] [US1] Додати unit-тести сутності `Visit` і некоректних атрибутів у `tests/unit/Visit.test.ts`.
- [X] T021 [P] [US1] Додати інтеграційні тести CRUD ізольованого SQLite-сховища у `tests/integration/SqliteVisitPersistenceService.test.ts`.
- [X] T022 [P] [US1] Додати HTTP-тести порожнього й непорожнього `GET /api/sportsclub` у `tests/http/sportsclubGet.test.ts`.
- [X] T023 [P] [US1] Додати HTTP-тести успішних `POST`, `PUT` і `DELETE` у `tests/http/sportsclubCrud.test.ts`.

### Implementation for User Story 1

- [X] T024 [P] [US1] Реалізувати предметні правила читання та CRUD для відвідувань у `src/domain/VisitService.ts`.
- [X] T025 [P] [US1] Реалізувати контролер сценаріїв перегляду й зміни відвідувань у `src/controller/sportsclubController.ts`.
- [X] T026 [P] [US1] Реалізувати перетворення предметних результатів у HTTP-коди й JSON-відповіді у `src/view/sportsclubWebView.ts`.
- [X] T027 [US1] Реєструвати маршрути `GET /api/sportsclub`, `POST /api/sportsclub`, `PUT /api/sportsclub/{id}` і `DELETE /api/sportsclub/{id}` у `src/infrastructure/ExpressWebServer.ts`.
- [X] T028 [US1] Зв'язати вид, контролер, предметну модель і persistence-сервіс у `src/app/composition.ts`.
- [X] T029 [US1] Перенести локальну вебсторінку перегляду, створення, виправлення та видалення до `public/index.html`.
- [X] T030 [P] [US1] Перенести сценарій надсилання HTTP-запитів і повторного читання таблиці до `public/script.js`.
- [X] T031 [P] [US1] Перенести оформлення локального вебінтерфейсу до `public/style.css`.
- [X] T032 [US1] Забезпечити перечитування даних після кожної зміни через актуальний persistencе-сервіс у `src/controller/sportsclubController.ts`.

**Checkpoint**: At this point, User Story 1 should be fully functional and testable independently.

---

## Phase 4: User Story 2 - Збереження Java-предметних відмов (Priority: P1)

**Goal**: Некоректні дані, дублікат ідентифікатора, невідомий запис і неактивний абонемент повертають узгоджені предметні й HTTP-відмови без зміни даних.

**Independent Test**: Для кожного правила перевірити валідний і невідповідний запит, очікуваний HTTP-код і незмінний стан ізольованої SQLite-бази.

### Tests for User Story 2

- [X] T033 [P] [US2] Додати unit-тести порожніх і некоректних `visitId`/`visitDate`, дублікату та невідомого запису у `tests/unit/Visit.test.ts`.
- [X] T034 [P] [US2] Додати unit-тести активного, замороженого й завершеного `Membership` у `tests/unit/Membership.test.ts`.
- [X] T035 [P] [US2] Додати HTTP-тести відмов `400`, `404` і `409` для трьох операцій зміни у `tests/http/sportsclubErrors.test.ts`.
- [X] T036 [P] [US2] Додати інтеграційні перевірки відсутності часткового оновлення БД після відмови у `tests/integration/SqliteVisitPersistenceService.test.ts`.

### Implementation for User Story 2

- [X] T037 [US2] Реалізувати перевірку обов'язкових і валідних атрибутів `Visit` у `src/domain/Visit.ts`.
- [X] T038 [US2] Реалізувати предметну перевірку унікальності `visitId` у `src/domain/VisitService.ts`.
- [X] T039 [US2] Реалізувати перевірку наявності запису перед виправленням і видаленням у `src/domain/VisitService.ts`.
- [X] T040 [US2] Реалізувати перевірку активності `Membership` перед усіма операціями зміни у `src/domain/AccessControlSystem.ts`.
- [X] T041 [US2] Реалізувати предметні відмови для некоректних даних, дублікату, невідомого запису й неактивного абонемента у `src/domain/OperationResult.ts`.
- [X] T042 [US2] Перетворити предметні відмови на узгоджені відповіді `400`, `404` і `409` у `src/view/sportsclubWebView.ts`.
- [X] T043 [US2] Забезпечити atomicity перевірки та збереження змін у `src/persistence/SqliteVisitPersistenceService.ts`.

**Checkpoint**: At this point, User Stories 1 AND 2 should both work independently.

---

## Phase 5: User Story 3 - Канонічне перенесення Java-поведінки (Priority: P1)

**Goal**: Вихідний Java-проєкт збережено без змін у `legacy-java`, а предметні сутності та маршрути TypeScript реалізовано за канонічною поведінкою задач 002–004.

**Independent Test**: Порівняти вихідний вміст `legacy-java/src/` і `legacy-java/pom.xml` із копією до перенесення, а потім порівняти типи маршрутів, відповіді й стан БД із Java-сценаріями.

### Tests for User Story 3

- [X] T044 [P] [US3] Додати unit-тести предметних модулів `ClubParticipant`, `ClubMember`, `Instructor`, `Administrator`, `TrainingSession` і `Hall` у `tests/unit/DomainMigration.test.ts`.
- [X] T045 [P] [US3] Додати unit-тести контракту розкладу `IClassSchedule` і доступу `AccessControlSystem` у `tests/unit/DomainContracts.test.ts`.
- [X] T046 [P] [US3] Додати перевірку повної поведінки JSON-маршрутів проти канонічних fixture-файлів у `tests/http/migrationParity.test.ts` і `tests/fixtures/java-parity/`.
- [X] T047 [P] [US3] Додати перевірку незмінності ідентифікатора та стану БД після перезапуску у `tests/integration/migrationParity.test.ts`.

### Implementation for User Story 3

- [X] T048 [P] [US3] Перенести предметну модель `ClubParticipant` і похідні ролі до `src/domain/ClubParticipant.ts`.
- [X] T049 [P] [US3] Перенести предметну модель `ClubMember` до `src/domain/ClubMember.ts`.
- [X] T050 [P] [US3] Перенести предметну модель `Instructor` і створення валідного заняття до `src/domain/Instructor.ts`.
- [X] T051 [P] [US3] Перенести предметну модель `Administrator` до `src/domain/Administrator.ts`.
- [X] T052 [P] [US3] Створити TypeScript-контракт `IClassSchedule` у `src/domain/IClassSchedule.ts`.
- [X] T053 [P] [US3] Перенести предметні моделі `TrainingSession` і `Hall` до `src/domain/TrainingSession.ts` і `src/domain/Hall.ts`.
- [X] T054 [US3] Переконатися, що `legacy-java/` не змінюється майбутніми змінами та містить вихідні `src/` і `pom.xml`.
- [X] T055 [US3] Перевірити ручним порівнянням HTTP-коди, JSON-відповіді та стан БД TypeScript-сценаріїв із канонічними fixture-файлами в `tests/fixtures/java-parity/` і сценаріями в `specs/005-typescript-migration/quickstart.md`.

**Checkpoint**: All user stories should now be independently functional.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories.

- [X] T056 Провести сувору перевірку типів усіх TypeScript-файлів через `npm.cmd run typecheck`.
- [X] T057 Запустити повний набор Vitest-тестів через `npm.cmd test`, `npm.cmd run test:http` і `npm.cmd run test:integration`.
- [X] T058 Запустити локальний застосунок через `npm.cmd run dev` на порту 8080 і перевірити стартову сторінку.
- [X] T059 Перевірити збереження даних після перезапуску сервера та ізоляцію тимчасових тестових SQLite-баз.
- [X] T060 Перевірити відповідність усіх англійських імен і українських пояснень вимогам конституції та оновити супровідну документацію в `README.md`.
- [X] T061 Перевірити, що SQL знаходиться лише в `src/persistence/`, а Express-залежність — лише в `src/infrastructure/ExpressWebServer.ts`.
- [X] T062 Перевірити канонічний набір предметних класів і маршрутів проти таблиці відповідності в `specs/005-typescript-migration/spec.md`.
- [X] T063 Виконати перевірки успіху та відмов із `specs/005-typescript-migration/quickstart.md` проти локального запуска і виміряти час перегляду або створення у мілісекундах; автоматично відхиляти сценарій при значенні 120 000 мс або більше.
- [X] T064 Створити канонічні JSON-fixtures у `tests/fixtures/java-parity/`, де кожен сценарій містить назву, метод, маршрут, початковий стан БД, тіло запиту, очікуваний HTTP-код, очікуване JSON-тіло та кінцевий стан БД.
- [X] T065 Створити Vitest-завантажувач цих JSON-fixtures у `tests/integration/javaParityFixtures.test.ts`, який порівнює код HTTP, JSON-тело і стан SQLite з очікуваними даними.
- [X] T066 Актуалізувати діаграму класів за новим TypeScript-кодом у `docs/class.mmd`.
- [X] T067 Актуалізувати діаграму послідовностей за новими MVC-маршрутами й операціями SQLite у `docs/sequence.mmd`.
- [X] T068 Створити Mermaid-діаграму станів сутностей і життєвих циклів відвідувань у `docs/state.mmd`.
- [X] T069 Актуалізувати компонентну діаграму TypeScript-застосунку й Express/MVC/persistence-меж у `docs/component.puml`.
- [X] T070 Створити CRC-таблицю «клас — обов'язки — співвиконавці» для нових TypeScript-класів і модулів у `docs/crc.md`.
- [X] T071 Звірити `docs/class.mmd`, `docs/sequence.mmd`, `docs/state.mmd`, `docs/component.puml` і `docs/crc.md` із фактичними класами, маршрутами, станами та залежностями нового коду.

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately.
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories.
- **User Stories (Phase 3+)**: All depend on Foundational phase completion.
  - User stories can proceed in parallel if implementation capacity is available.
  - Recommended delivery order: US1 → US2 → US3.
- **Polish (Phase 6)**: Depends on completion of all desired user stories.

### User Story Dependencies

- **US1 (P1)**: Can start after Phase 2; depends on persistence and web foundations.
- **US2 (P1)**: Can start after Phase 2; reuses Visit, Membership, persistence and view foundations.
- **US3 (P1)**: Can start after Phase 2; depends on preserved Java source and the migrated domain foundations.

### Within Each User Story

- Tests must be written before implementation and must initially fail.
- Domain entities before services.
- Services before controllers and endpoints.
- Core implementation before integration and UI polish.
- Story complete before moving to the next priority.

## Parallel Opportunities

- Setup tasks T002, T004, T005 і T006 можуть виконуватися паралельно після базового визначення структури.
- Foundational tasks T008–T015 можуть виконуватися паралельно за незалежними файлами.
- У US1 тестові файли T020–T023 можуть створюватися паралельно.
- У US1 статичні файли T029–T031 можуть створюватися паралельно.
- У US2 тестові файли T033–T036 можуть створюватися паралельно.
- У US3 предметні модулі T048–T053 можуть переноситися паралельно після затвердження канонічних правил.

---

## Parallel Example: User Story 1

```text
Task: "T020 [P] [US1] Додати unit-тести сутності Visit у tests/unit/Visit.test.ts"
Task: "T021 [P] [US1] Додати integration-тести SQLite-сховища у tests/integration/SqliteVisitPersistenceService.test.ts"
Task: "T022 [P] [US1] Додати HTTP-тести GET у tests/http/sportsclubGet.test.ts"
Task: "T023 [P] [US1] Додати HTTP-тести POST, PUT і DELETE у tests/http/sportsclubCrud.test.ts"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: User Story 1.
4. STOP and VALIDATE: run US1 tests and the clean-state quickstart scenario.
5. Deploy/demo only after the independent test passes.

### Incremental Delivery

1. Complete Setup + Foundational.
2. Add US1 and validate the CRUD MVP.
3. Add US2 and validate Java-compatible refusals.
4. Add US3 and validate migration parity and `legacy-java` preservation.
5. Complete Polish and cross-cutting validation.

### Parallel Team Strategy

1. Team completes Setup + Foundational together.
2. After Foundational completion:
   - Developer A: User Story 1.
   - Developer B: User Story 2.
   - Developer C: User Story 3.
3. Reintegrate and execute the full cross-cutting verification phase.

---

## Notes

- [P] tasks = different files, no dependencies.
- [Story] label maps task to traceability for each user story.
- Each user story should be independently completable and testable.
- Verify tests fail before implementing.
- Commit after each task or logical group.
- Stop at checkpoints to validate story independently.
- Avoid vague tasks, same-file conflicts and cross-story dependencies that break independence.

---

## Phase 7: Convergence

- [X] T072 Реалізувати канонічне бронювання заняття та методи розкладу в `src/domain/ClubMember.ts` і `src/domain/IClassSchedule.ts` per US3/FR-001 (partial)
- [X] T073 Реалізувати резервування місць та реєстрацію заповненості залу в `src/domain/TrainingSession.ts` і `src/domain/Hall.ts` per таблиця відповідності/FR-001 (partial)
- [X] T074 Створити відсутній unit-тест IClassSchedule і AccessControlSystem у `tests/unit/DomainContracts.test.ts` per SC-001/T045 (partial)

---

## Phase 8: Convergence

- [X] T075 Актуалізувати шлях локальної SQLite-бази на `data/sportsclub.sqlite` у `docs/component.puml` per plan: Storage/T069/T071 (partial)

## Phase 9: Convergence

- [X] T076 Не потрібне: повторний `visitId` має поверта́ти HTTP 400 відповідно до `legacy-java/src/main/java/club/Membership.java` і `specs/004-mvc-web-interface/contracts/visits-api.md`; попередня позначка як розбіжність скасована (contradicts)
- [X] T077 Додати перевірку реальної календарної валідності `visitDate`, зокрема неможливих дат типу `2026-02-31`, у `src/domain/Visit.ts` та unit-тестах порушень per FR-008/Edge Cases (partial)
