# Tasks: Імітаційний прототип системи спортивного клубу

**Input**: Design documents from `/specs/002-java-club-prototype/`

**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/, quickstart.md

**Tests**: Tests are not separately requested; validation is performed through compilation and console demonstration.

**Organization**: Tasks are grouped by user story to enable independent implementation and testing.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Tasks include exact repository paths.

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Initialize the minimal Java project structure.

- [X] T001 Створити каталог вихідного коду `src/club/` і каталог компіляції `out/` у корені проєкту
- [X] T002 [P] Створити точку входу консольної демонстрації `src/club/SportsClubDemo.java`
- [X] T003 [P] Додати базовий кореневий опис запуску у `README.md`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Implement shared types and interfaces required by every user story.

**⚠️ CRITICAL**: No user story work can begin until this phase is complete.

- [X] T004 Створити абстрактний базовий клас `ClubParticipant` з атрибутами `participantId`, `name` і абстрактним `getRole()` у `src/club/ClubParticipant.java`
- [X] T005 Створити інтерфейс розкладу `IClassSchedule` з `viewSchedule()` і `updateSchedule(TrainingSession)` у `src/club/IClassSchedule.java`
- [X] T006 [P] Створити модель залу `Hall` із місткістю, поточною заповненістю та перевіркою робочих годин у `src/club/Hall.java`
- [X] T007 [P] Створити модель заняття `TrainingSession` із перевіркою даних і резервуванням місця у `src/club/TrainingSession.java`
- [X] T008 Створити модель відвідування `Visit` із ідентифікатором, датою, членом і заняттям у `src/club/Visit.java`
- [X] T009 Створити систему контролю доступу `AccessControlSystem` із перевіркою члена й абонемента у `src/club/AccessControlSystem.java`
- [X] T010 Створити консольний конструктор демонстраційних даних у `src/club/SportsClubDemo.java`

**Checkpoint**: Foundation ready - shared classes and dependencies are available.

---

## Phase 3: User Story 1 - Purchase and Book (Priority: P1) 🎯 MVP

**Goal**: Demonstrate membership purchase and session booking, including duplicate and full-capacity rejection.

**Independent Test**: Run `SportsClubDemo` with an active membership and an available seat; verify purchase, successful booking, repeated-booking rejection, and full-session rejection.

- [X] T011 [P] [US1] Створити модель `Membership` зі станами, датами, валідатором і методом реактивації у `src/club/Membership.java`
- [X] T012 [US1] Реалізувати клас `ClubMember`, успадкування від `ClubParticipant`, операції придбання та бронювання у `src/club/ClubMember.java`
- [X] T013 [US1] Забезпечити явне впровадження `AccessControlSystem` у конструкторі `Membership` у `src/club/Membership.java`
- [X] T014 [US1] Реалізувати перевірку повторного бронювання одного заняття одним членом у `src/club/ClubMember.java`
- [X] T015 [US1] Реалізувати успішне й відхилене бронювання через `Visit` і `TrainingSession` у `src/club/ClubMember.java`
- [X] T016 [US1] Додати послідовність придбання абонемента й бронювання до `src/club/SportsClubDemo.java`

**Checkpoint**: User Story 1 works independently and demonstrates purchase and booking behavior.

---

## Phase 4: User Story 2 - Schedule and Occupancy (Priority: P2)

**Goal**: Demonstrate instructor schedule creation and administrator occupancy reporting.

**Independent Test**: Run the demo to verify a valid session is added to the schedule and the administrator reports available seats and occupancy.

- [X] T017 [P] [US2] Реалізувати клас `Instructor` з успадкуванням, роллю та створенням заняття у `src/club/Instructor.java`
- [X] T018 [P] [US2] Реалізувати клас `Administrator` з переглядом розкладу і заповненості залу у `src/club/Administrator.java`
- [X] T019 [US2] Реалізувати контракт `IClassSchedule` у класах ролей `ClubMember`, `Instructor` і `Administrator` у `src/club/`
- [X] T020 [US2] Додати валідацію тренувального заняття: повні дані, допустимий час і місткість у `src/club/TrainingSession.java`
- [X] T021 [US2] Додати консольну демонстрацію створення розкладу й перегляду заповненості у `src/club/SportsClubDemo.java`
- [X] T022 [US2] Додати консольне відхилення некоректних даних заняття і відсутності запланованих занять у `src/club/SportsClubDemo.java`

**Checkpoint**: User Stories 1 and 2 work together and remain independently observable.

---

## Phase 5: User Story 3 - Freeze Membership (Priority: P3)

**Goal**: Demonstrate `Active -> Frozen -> Active` membership state transitions.

**Independent Test**: Run the demo with an active membership, freeze it by date range or days, then reactivate it and verify Ukrainian state messages.

- [X] T023 [P] [US3] Реалізувати стани і переходи абонемента у `src/club/Membership.java`
- [X] T024 [P] [US3] Реалізувати перевантажені методи `freeze(LocalDate, LocalDate)` і `freeze(int)` у `src/club/Membership.java`
- [X] T025 [US3] Реалізувати операцію `freezeMembership(Membership)` у `src/club/ClubMember.java`
- [X] T026 [US3] Додати перевірку некоректного періоду, повторного заморожування, прострочення та ануляції у `src/club/Membership.java`
- [X] T027 [US3] Додати консольну демонстрацію заморожування і реактивації до `src/club/SportsClubDemo.java`
- [X] T028 [US3] Узгодити переходи станів з діаграмою `docs/state.mmd` і перевірити відсутність зворотних незаконних переходів

**Checkpoint**: All three user stories are independently demonstrable and compose into one run.

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Complete documentation, UML/CRC consistency, and root-level validation.

- [X] T029 Оновити консольні класи й демонстраційні виклики відповідно до `docs/sequence.mmd`
- [X] T030 Порівняти кожний клас, атрибут і метод із `docs/class.mmd` і виправити розбіжності
- [X] T031 Перевірити атрибути ролей і варіанти використання за `docs/usecase.puml`
- [X] T032 Актуалізувати CRC-картки усіх реалізованих класів у `docs/crc.xlsx`
- [X] T033 Перевірити переходи станів у `docs/state.mmd`
- [X] T034 Доповнити `README.md` однією послідовністю точних команд компіляції та запуску з кореня проєкту
- [X] T035 Виконати компіляцію `javac -encoding UTF-8 -d out src/club/*.java` і усунути помилки
- [X] T036 Виконати запуск `java -Dfile.encoding=UTF-8 -cp out club.SportsClubDemo` і перевірити його завершення менше ніж за 1 секунду
- [X] T037 Перевірити консольні українськомовні повідомлення за контрактом `specs/002-java-club-prototype/contracts/console-contract.md`
- [X] T038 Провести фінальну перевірку відсутності зовнішніх залежностей, мережі, бази даних і файлової роботи предметних даних

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies.
- **Foundational (Phase 2)**: Depends on Setup completion and blocks all user stories.
- **User Stories (Phase 3+)**: Depend on Foundational completion; P1 → P2 → P3 is the recommended order.
- **Polish (Final Phase)**: Depends on all selected user stories.

### User Story Dependencies

- **User Story 1 (P1)**: Depends only on Foundational classes.
- **User Story 2 (P2)**: Depends on Foundational; uses session and hall models from P1 foundation.
- **User Story 3 (P3)**: Depends on Membership foundation and integrates ClubMember booking scenarios.

### Parallel Opportunities

- T003 can run alongside T002.
- T006-T009 can run in parallel after the foundational class headers are defined.
- T011-T012 can run in parallel with the initial ClubMember structure.
- US2 role classes T018-T019 can be implemented in parallel.
- Documentation consistency tasks T030-T033 can run independently after implementation.

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup.
2. Complete Phase 2: Foundational.
3. Complete Phase 3: User Story 1.
4. Compile and run the demo.

5. Stop and validate membership purchase and booking independently.

### Incremental Delivery

1. Deliver P1 purchase and booking.
2. Add P2 schedule and occupancy.
3. Add P3 freeze and reactivate.
4. Complete documentation, CRC, UML consistency, README and final console validation.

## Phase 7: Convergence

- [X] T039 Додати перевірку активного абонемента члена перед бронюванням у `src/club/ClubMember.java` per US1/AC2, FR-016 (partial)
- [X] T040 Додати перевірку завершення строку та автоматичний перехід абонемента у стан `Expired` у `src/club/Membership.java` per Edge Case «прострочений абонемент» (partial)
- [X] T041 Синхронізувати фактичні getters, поля й зв’язки у `docs/class.mmd` та CRC-картки в `docs/crc.xlsx` per FR-010, FR-011 (partial)

## Phase 8: Convergence

- [ ] T042 Узгодити фактичну послідовність придбання абонемента й перевірки доступу з `docs/sequence.mmd` у `src/club/ClubMember.java`, `src/club/Membership.java` і `src/club/AccessControlSystem.java` per SC-004 (partial)
- [ ] T043 Замінити англомовні назви станів у консольному виведенні на українські «Активний», «Заморожений» і «Прострочений» у `src/club/ClubMember.java` і `src/club/SportsClubDemo.java` per FR-002, SC-002, US1/AC1, US3/AC1 (contradicts)
- [ ] T044 Обмежити перевірку доступу абонементом у стані `Active`, щоб заморожений абонемент не проходив перевірку у `src/club/Membership.java` і `src/club/AccessControlSystem.java` per FR-014, Edge Cases (contradicts)
- [ ] T045 Дозволити `activate()` лише для переходу `Inactive -> Active` і заборонити повторну активацію `Cancelled` або `Expired` у `src/club/Membership.java` per docs/state.mmd, Edge Cases (contradicts)
- [ ] T046 Перевіряти дійсне завершення періоду заморожування перед поновленням у `src/club/Membership.java` або явно відхиляти дострокове `reactivate()` відповідно до `US3/AC2` і `docs/state.mmd` per US3/AC2 (partial)
