# Tasks: MVC-вебінтерфейс перегляду й зміни Visit

**Input**: Проєктні артефакти `/specs/004-mvc-web-interface/`

**Prerequisites**: `plan.md`, `spec.md`, `research.md`, `data-model.md`, `contracts/visits-api.md`

**Organization**: Завдання згруповані за трьома P1-історіями, щоб кожну можна
реалізувати й перевірити окремо.

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Підготувати проєкт до роботи Javalin, JSON і статичних ресурсів

- [ ] T001 Додати залежності Javalin 6, Jackson `jackson-databind` і `slf4j-simple` у `pom.xml`
- [ ] T002 Зберегти налаштування Java 21, Maven i exec main class у `pom.xml`
- [ ] T003 Створити каталог статичних ресурсів `src/main/resources/public/`
- [ ] T004 Підготувати пакети MVC та інфраструктури у `src/main/java/club/`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Реалізувати спільні межі MVC, збереження й провайдинг залежностей

**⚠️ CRITICAL**: Ця фаза блокує всі P1-історії

- [ ] T005 Доповнити інтерфейс CRUD-методами пошуку, оновлення й видалення у `src/main/java/club/persistence/VisitPersistenceService.java`
- [ ] T006 Реалізувати пошук, оновлення й видалення записів у `src/main/java/club/persistence/SqliteVisitPersistenceService.java`
- [ ] T007 Додати предметні методи читання, додавання, виправлення й видалення у `src/main/java/club/Membership.java`
- [ ] T008 Додати перевірки обов'язкових полів, унікальності `visitId`, наявності запису й активності поточного `Membership` у `src/main/java/club/Membership.java`
- [ ] T009 Додати предметний результат операції з українським успіхом або причиною відмови у `src/main/java/club/Membership.java`
- [ ] T010 Створити новий контролер `src/main/java/club/sportsclubController.java` без SQL, доступу до БД і вебфреймворку
- [ ] T011 Створити вигляд `src/main/java/club/sportsclubWebView.java` для кодів 200/201/400/404/409 і українських JSON-повідомлень
- [ ] T012 Створити інтерфейс вебсервера без типів Javalin у `src/main/java/club/infrastructure/WebServer.java`
- [ ] T013 Створити Javalin-реалізацію з Jackson і маршрутами у `src/main/java/club/infrastructure/JavalinWebServer.java`
- [ ] T014 Доповнити прив'язки Google Guice у `src/main/java/club/persistence/PersistenceModule.java`
- [ ] T015 Видалити консольні сценарії та статичний HTML-генератор із виклику `src/main/java/club/SportsClubDemo.java`
- [ ] T016 Налаштувати головний клас на отримання `Membership`, вигляду, контролера й вебсервера з Guice у `src/main/java/club/SportsClubDemo.java`
- [ ] T017 Замінити Maven-конфігурацію запуску головного класу на вебсервер у `pom.xml`

**Checkpoint**: Фундамент готовий; усі P1-історії можуть використовувати спільні MVC- і інфраструктурні компоненти

---

## Phase 3: User Story 1 - Перегляд збережених Visit (Priority: P1) 🎯 MVP

**Goal**: Користувач бачить усі записи `Visit` із SQLite або зрозумілий порожній стан

**Independent Test**: Запустити застосунок, відкрити `http://localhost:8080/`
і порівняти таблицю з результатом `GET /api/sportsclub`

- [ ] T018 [P] [US1] Створити темну HTML-таблицю і форму в `src/main/resources/public/index.html`
- [ ] T019 [P] [US1] Створити темний стиль без сторонніх бібліотек у `src/main/resources/public/style.css`
- [ ] T020 [US1] Реалізувати модельний метод читання всіх записів у `src/main/java/club/Membership.java`
- [ ] T021 [US1] Реалізувати читання у контролері `src/main/java/club/sportsclubController.java`
- [ ] T022 [US1] Підготувати читання як HTTP 200 із списком або порожнім масивом у `src/main/java/club/sportsclubWebView.java`
- [ ] T023 [US1] Додати маршрут `GET /api/sportsclub` у `src/main/java/club/infrastructure/JavalinWebServer.java`
- [ ] T024 [US1] Реалізувати початкове завантаження таблиці у `src/main/resources/public/script.js`
- [ ] T025 [US1] Налаштувати віддачу статичних файлів Javalin із `src/main/resources/public/`

**Checkpoint**: User Story 1 працює самостійно: порожня і заповнена таблиця показують актуальні SQLite-дані

---

## Phase 4: User Story 2 - Додавання Visit через форму (Priority: P1)

**Goal**: Користувач додає коректний `Visit`, бачить успіх або відмову й отримує оновлений список

**Independent Test**: Додати новий коректний запис, повторити той самий `visitId`
і перевірити відмову HTTP 400 без зміни БД

- [ ] T026 [P] [US2] Додати поля `visitId` і `visitDate` до форми у `src/main/resources/public/index.html`
- [ ] T027 [P] [US2] Оформити повідомлення успіху й відмови в темному стилі у `src/main/resources/public/style.css`
- [ ] T028 [US2] Реалізувати предметне додавання і перевірку активного `Membership` у `src/main/java/club/Membership.java`
- [ ] T029 [US2] Реалізувати створення `Visit` із даних запиту в `src/main/java/club/sportsclubController.java`
- [ ] T030 [US2] Підготувати успіх HTTP 201 і відмови HTTP 400/409 у `src/main/java/club/sportsclubWebView.java`
- [ ] T031 [US2] Додати маршрут `POST /api/sportsclub` у `src/main/java/club/infrastructure/JavalinWebServer.java`
- [ ] T032 [US2] Реалізувати надсилання POST і поведінку форми у `src/main/resources/public/script.js`
- [ ] T033 [US2] Після успіху очищати форму, а після відмови зберігати введені значення у `src/main/resources/public/script.js`

**Checkpoint**: User Story 2 працює самостійно: коректне додавання змінює БД, некоректне не змінює її

---

## Phase 5: User Story 3 - Виправлення й видалення Visit (Priority: P1)

**Goal**: Користувач виправляє `visitDate` або видаляє запис за незмінним `visitId`

**Independent Test**: Виправити й видалити наявний запис, потім перевірити HTTP 404
для невідомого `visitId` і HTTP 409 за неактивного `Membership`

- [ ] T034 [P] [US3] Додати кнопки «Змінити» й «Видалити» у рядки таблиці у `src/main/resources/public/index.html`
- [ ] T035 [P] [US3] Візуально відрізнити кнопку видалення в `src/main/resources/public/style.css`
- [ ] T036 [US3] Реалізувати предметне виправлення з незмінним `visitId` у `src/main/java/club/Membership.java`
- [ ] T037 [US3] Реалізувати предметне видалення й перевірку наявності запису у `src/main/java/club/Membership.java`
- [ ] T038 [US3] Передавати виправлення й видалення з контролера до моделі у `src/main/java/club/sportsclubController.java`
- [ ] T039 [US3] Підготувати відповіді HTTP 200/404/409 у `src/main/java/club/sportsclubWebView.java`
- [ ] T040 [US3] Додати маршрути `PUT /api/sportsclub/{id}` і `DELETE /api/sportsclub/{id}` у `src/main/java/club/infrastructure/JavalinWebServer.java`
- [ ] T041 [US3] Реалізувати кнопки зміни, видалення й перечитування таблиці у `src/main/resources/public/script.js`

**Checkpoint**: User Story 3 працює самостійно: виправлення й видалення узгоджені з БД і правилами моделі

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Завершити документацію, UML і комплексну перевірку

- [ ] T042 Оновити UML-класи з namespace model/view/controller/infrastructure у `docs/class.mmd`
- [ ] T043 Оновити UML-послідовності з box model/view/controller/infrastructure у `docs/sequence.mmd`
- [ ] T044 Створити діаграму компонентів PlantUML у `docs/component.puml`
- [ ] T045 Видалити клас і виклик статичного HTML-генератора задачі 003 з проєкту
- [ ] T046 Оновити `README.md` описом MVC, командами Maven, адресою, маршрутами, правилами й темним стилем
- [ ] T047 Перевірити повний сценарій запуску за `specs/004-mvc-web-interface/quickstart.md`
- [ ] T048 Перевірити збірку Maven і виконання всіх маршрутів у локальному браузері

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: Немає попередників; можна починати одразу
- **Foundational (Phase 2)**: Залежить від Setup і блокує всі P1-історії
- **User Stories (Phases 3–5)**: Після завершення Foundational можуть виконуватись паралельно
- **Polish (Phase 6)**: Після завершення всієї потрібної P1-функціональності

### User Story Dependencies

- **US1 (P1)**: Не залежить від US2 або US3
- **US2 (P1)**: Використовує спільний MVC-фундамент; незалежна від US3
- **US3 (P1)**: Використовує спільний MVC-фундамент; незалежна від US2

### Within Each User Story

- Спочатку статичні/контрактні частини, потім модель і контролер
- Модель перед сервісами/інфраструктурою змін даних
- Вигляд перед завершальним підключенням Javalin-маршрутів
- Кожна історія завершується перевіркою її acceptance scenarios

---

## Parallel Example: User Story 1

```text
T018 Створити index.html паралельно з T019 Створити style.css
T026 Створити поля форми US2 паралельно з T027 Оформити CSS-повідомлення US2
T034 Додати рядкові кнопки US3 паралельно з T035 Оформити видалення US3
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Завершити Phase 1: Setup
2. Завершити Phase 2: Foundational
3. Реалізувати Phase 3: US1 — читання та порожній стан
4. Перевірити MVP у браузері й через `GET /api/sportsclub`
5. Додавати US2 і US3 лише після стабільного MVP

### Incremental Delivery

1. Setup + Foundational → спільна основа готова
2. Додати US1 → незалежна перевірка читання
3. Додати US2 → незалежна перевірка додавання
4. Додати US3 → незалежна перевірка виправлення й видалення
5. Завершити UML, README й повний quickstart

---

## Notes

- Завдання позначені `[P]` стосуються різних файлів і не блокуються незавершеними паралельними завданнями.
- `[US1]`, `[US2]`, `[US3]` використовуються лише всередині відповідних історій.
- Кожне завдання містить точний шлях до файлу та перевірюваний результат.
