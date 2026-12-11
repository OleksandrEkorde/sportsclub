# Tasks: Збереження даних Sports Club через SQLite і Guice

**Input**: Design documents from `/specs/003-sqlite-guice-persistence/`

**Prerequisites**: plan.md, spec.md, research.md, data-model.md, contracts/, quickstart.md

**Organization**: Завдання згруповано за user stories для незалежної реалізації та перевірки кожної історії.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Завдання може виконуватися паралельно з іншим завданням без спільних незавершених залежностей.
- **[Story]**: Належність до конкретної user story: US1, US2, US3, US4 або US5.

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Створити Maven-структуру й підключити необхідні технології.

- [ ] T001 Перемістити вихідні класи предметної області з `src/club/*.java` до `src/main/java/club/*.java`.
- [ ] T002 Створити Maven-конфігурацію `pom.xml` із артефактом `sportsclub`, Java release 21 і плагіном для консольного запуску.
- [ ] T003 Додати до `pom.xml` залежності Google Guice 7.0.0, jakarta.inject API та sqlite-jdbc.
- [ ] T004 Додати до `pom.xml` Maven Surefire і JUnit 5 для майбутньої перевірки при потребі.
- [ ] T005 Створити каталог `src/test/java/club/` у корені репозиторію.

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Підготувати спільні класові межі та схему БД для всіх user stories.

**⚠️ CRITICAL**: Жодна user story не може бути повністю перевірена до завершення цієї фази.

- [ ] T006 Створити інтерфейс предметного сервісу `VisitPersistenceService` у `src/main/java/club/persistence/VisitPersistenceService.java`.
- [ ] T007 Створити реалізацію `SqliteVisitPersistenceService` у `src/main/java/club/persistence/SqliteVisitPersistenceService.java` із локальним шляхом до `target/sportsclub.db`.
- [ ] T008 Реалізувати в `src/main/java/club/persistence/SqliteVisitPersistenceService.java` створення каталогу `target`, таблиці `visits` і підключення до SQLite.
- [ ] T009 Реалізувати в `src/main/java/club/persistence/SqliteVisitPersistenceService.java` методи збереження та читання двох атрибутів `Visit`: `visitId` та `visitDate`.
- [ ] T010 Створити модуль Google Guice `PersistenceModule` у `src/main/java/club/persistence/PersistenceModule.java` і прив'язати `VisitPersistenceService` до `SqliteVisitPersistenceService`.
- [ ] T011 Перевірити збірку Maven перед роботою з user stories через `mvn clean package`.

**Checkpoint**: Базова структура, інтерфейс персистентності, SQLite-реалізація та модуль Guice готові.

---

## Phase 3: User Story 1 - Maven-збірка існуючого прототипу (Priority: P1) 🎯 MVP

**Goal**: Існуючий консольний прототип збирається та запускається лише через Maven у Java 21.

**Independent Test**: Команди Maven компілюють усі наявні класи, а запуск відтворює наявні українські консольні сценарії без втрати поведінки.

- [ ] T012 [P] [US1] Переналаштувати кореневий запуск у `pom.xml` для виконання `club.SportsClubDemo`.
- [ ] T013 [P] [US1] Перевірити сумісність усіх класів у `src/main/java/club/` із JDK 21 і стандартним кодуванням UTF-8.
- [ ] T014 [US1] Запустити початковий консольний сценарій через Maven у `SportsClubDemo` і переконатися в незмінності українських повідомлень.

**Checkpoint**: User Story 1 самостійно завершена; Maven-збірка й консольна демонстрація працюють.

---

## Phase 4: User Story 2 - Збереження атрибутів об'єкта-частини (Priority: P1)

**Goal**: Атрибути `visitId` і `visitDate` зберігаються у SQLite-файлі `target/sportsclub.db`.

**Independent Test**: Після одного запуску БД містить новий рядок `Visit`; повторний запуск додає рядок і не видаляє попередні.

- [ ] T015 [P] [US2] Додати до `src/main/java/club/Visit.java` предметний метод або передачу даних для отримання лише `visitId` та `visitDate`.
- [ ] T016 [US2] Додати предметно-смисловий метод збереження в `src/main/java/club/Membership.java`, який викликає абстракцію `VisitPersistenceService`.
- [ ] T017 [US2] Реалізувати в `SqliteVisitPersistenceService` SQL-додавання нового рядка без унікального обмеження на `visitId`.
- [ ] T018 [US2] Інтегрувати виклик збереження успішно створеного `Visit` у відповідний сценарій у `src/main/java/club/SportsClubDemo.java`.
- [ ] T019 [US2] Реалізувати повторне доповнення БД у `src/main/java/club/persistence/SqliteVisitPersistenceService.java` без зміни чи видалення попередніх рядків.

**Checkpoint**: User Story 2 самостійно завершена; SQLite-файл створюється і доповнюється новими рядками.

---

## Phase 5: User Story 3 - Впровадження єдиної залежності через Guice (Priority: P1)

**Goal**: `Membership` отримує залежність сервісу збереження через Constructor Injection і Guice.

**Independent Test**: Модуль прив'язує абстракцію до реалізації, контейнер створює `Membership`, а доменний клас не посилається на конкретну реалізацію напряму.

- [ ] T020 [P] [US3] Додати у `src/main/java/club/Membership.java` поле `final VisitPersistenceService`, конструктор із `@Inject` та збереження переданого сервісу.
- [ ] T021 [US3] Узгодити створення `Membership` у `src/main/java/club/` із конструкторами Guice так, щоб об'єкт отримувався через контейнер `Injector.getInstance(Membership.class)`.
- [ ] T022 [US3] Створити або оновити точку збірки контейнера Guice в `src/main/java/club/SportsClubDemo.java` через `PersistenceModule`.
- [ ] T023 [US3] Замінити пряме створення класу-цілого у `src/main/java/club/SportsClubDemo.java` отриманням `Membership` із контейнера Guice.
- [ ] T024 [US3] Переконатися, що клас `Membership` не імпортує і не посилається на `SqliteVisitPersistenceService`.

**Checkpoint**: User Story 3 самостійно завершена; єдина доменно-інфраструктурна залежність керується Guice.

---

## Phase 6: User Story 4 - Відображення збережених даних на статичній сторінці (Priority: P2)

**Goal**: Після сценаріїв створюється `target/visits.html` із даними фактичного SQLite-файлу.

**Independent Test**: Після запуску існує статична сторінка з двома колонками `visitId` і `visitDate`, рядки відсортовані за `visitId`.

- [ ] T025 [P] [US4] Створити генератор HTML у `src/main/java/club/persistence/VisitHtmlReportGenerator.java`, який отримує фактичні рядки БД.
- [ ] T026 [US4] Реалізувати у генераторі HTML таблицю з заголовками `visitId` і `visitDate`.
- [ ] T027 [US4] Реалізувати сортування рядків за `visitId` у зростаючому порядку перед записом HTML.
- [ ] T028 [US4] Записати підсумковий файл у точний шлях `target/visits.html`.
- [ ] T029 [US4] Додати зрозумілий порожній стан для випадку, коли таблиця SQLite не містить рядків.
- [ ] T030 [US4] Викликати генерацію HTML після завершення сценаріїв у `src/main/java/club/SportsClubDemo.java`.
- [ ] T031 [P] [US4] Реалізувати зрозуміле повідомлення про помилку, якщо неможливо створити файл `target/visits.html`.

**Checkpoint**: User Story 4 самостійно завершена; статична сторінка відображає фактичні дані БД або порожній стан.

---

## Phase 7: User Story 5 - Оновлена документація архітектури та запуску (Priority: P2)

**Goal**: README та UML-документація точно описують Maven, SQLite, HTML і повний Guice-потік.

**Independent Test**: README містить точні команди й шляхи, а обидві UML-діаграми відображають затверджену архітектуру.

- [ ] T032 [P] [US5] Оновити кореневий `README.md` з вимогою JDK 21, Maven-командами збірки й запуску та шляхами до БД та HTML.
- [ ] T033 [P] [US5] Оновити `docs/class.mmd`, додавши модуль Guice, прив'язку інтерфейсу до реалізації та Constructor Injection у `Membership`.
- [ ] T034 [P] [US5] Оновити `docs/sequence.mmd`, показавши створення контейнера, прив'язку, отримання `Membership`, впровадження сервісу та збереження/читання даних.
- [ ] T035 [US5] Узгодити в `docs/class.mmd` та `docs/sequence.mmd` агрегацію `Membership — Visit` як зв'язок цілого і частини.
- [ ] T036 [US5] Перевірити відповідність змісту `README.md` фактичним Maven-командам і точним шляхам артефактів.

**Checkpoint**: User Story 5 самостійно завершена; документація й діаграми узгоджені з реалізацією.

---

## Final Phase: Polish & Cross-Cutting Concerns

**Purpose**: Завершити узгодження, перевірки та артефакти для всіх user stories.

- [ ] T037 [P] Оновити `specs/003-sqlite-guice-persistence/quickstart.md` за фактичними Maven-командами та результатами запуску.
- [ ] T038 [P] Перевірити наявність і вміст `target/sportsclub.db` після першого запуску.
- [ ] T039 [P] Перевірити наявність і вміст `target/visits.html` після запуску.
- [ ] T040 Перевірити повторний запуск: попередні рядки зберігаються, а нові рядки `Visit` додаються.
- [ ] T041 [P] Перевірити зрозумілі повідомлення для неможливості створити або прочитати `target/sportsclub.db`.
- [ ] T042 Перевірити повний цикл через `mvn clean package` і виконавчу Maven-команду з кореня репозиторію.
- [ ] T043 Перевірити узгодження плану, специфікації, моделі даних, контракту та реалізованих файл-шляхів.

---

## Dependencies & Execution Order

### Phase Dependencies

- **Phase 1 Setup**: Не має зовнішніх залежностей і може початися одразу.
- **Phase 2 Foundational**: Залежить від завершення Setup і блокує всі user stories.
- **User Stories (Phases 3–7)**: Всі залежать від завершення Foundational; рекомендований порядок P1 → P2 → P3 → P4 → P5.
- **Final Phase**: Залежить від завершення всіх бажаних user stories.

### User Story Dependencies

- **US1 (P1)**: Залежить тільки від Foundational і є базовою перевіркою Maven-проекту.
- **US2 (P1)**: Використовує інтерфейс і реалізацію персистентності після завершення Foundational.
- **US3 (P1)**: Залежить від інтерфейсу персистентності та конструктора `Membership`; її блокують US2 лише на рівні інтеграції.
- **US4 (P2)**: Потребує читання даних від реалізації SQLite з US2.
- **US5 (P2)**: Залежить від фінальної архітектури US2–US4 і точних шляхів артефактів.

### Within Each User Story

- Реалізація моделі перед викликом сервісу.
- Сервіс персистентності перед інтеграцією у сценарій.
- Guice-модуль перед отриманням класу-цілого з контейнера.
- Генерація HTML після читання фактичних даних SQLite.
- Документація й UML оновлюються після архітектурного рішення.

---

## Parallel Opportunities

- У Phase 1 завдання T001–T005 мають бути розподілені без одночасного редагування однакових файлів.
- У Phase 2 T006 і T010 можна розробляти після фіксації інтерфейсу; T007–T009 належать одному файлу й виконуються послідовно.
- US1: T012 і T013 паралельні різними частинами конфігурації та перевірки.
- US2: T015 паралельна T016 до моменту з'єднання їх в інтерграції.
- US3: T020 і T022 можна розробляти в різних файлах, але T023 залежить від обох.
- US4: T025–T027 спочатку залежні через спільний клас генератора; паралелізувати пізнішу документацію й перевірку.
- US5: T031, T032 і T033 паралельні між README і різними UML-файлами.

---

## Parallel Example: User Story 1

```text
T012 [US1] Переналаштувати Maven-запуск у pom.xml.
T013 [US1] Перевірити сумісність коду в src/main/java/club/ із JDK 21.
```

## Parallel Example: User Story 5

```text
T032 [P] [US5] Оновити README.md.
T033 [P] [US5] Оновити docs/class.mmd.
T034 [P] [US5] Оновити docs/sequence.mmd.
```

---

## Implementation Strategy

### MVP First

1. Завершити Phase 1 Setup.
2. Завершити Phase 2 Foundational.
3. Завершити US1: Maven-збірка та запуск.
4. Завершити US2: SQLite-збереження.
5. Завершити US3: Guice та Constructor Injection.
6. Перевірити MVP до додавання HTML і розширеної документації.

### Incremental Delivery

1. Завершити Setup і Foundational.
2. Додати US1 — перевірити Maven-інкремент.
3. Додати US2 — перевірити збереження та повторні записи.
4. Додати US3 — перевірити контейнер і впровадження залежності.
5. Додати US4 — перевірити HTML-представлення.
6. Додати US5 — завершити документацію та UML.

## Notes

- [P] означає різні файли або відсутність залежності від незавершених завдань.
- Мітки [US1]–[US5] забезпечують трасування задач до user stories.
- Повні шляхи до файлів наведені в кожному описі завдання.
