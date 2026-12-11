# Implementation Plan: Імітаційний прототип системи спортивного клубу

**Branch**: `002-java-club-prototype` | **Date**: 2026-12-11 | **Spec**: [spec.md](./spec.md)

**Input**: Feature specification from `/specs/002-java-club-prototype/spec.md`

## Summary

Створити мінімальний консольний Java-прототип предметної області «Спортивний клуб» без зовнішніх залежностей і постійного збереження. Прототип автоматично демонструє придбання абонемента, бронювання заняття, формування розкладу, контроль заповненості та заморожування з поновленням. Реалізація та всі елементи документації `docs` мають лишатися прямо узгодженими.

## Technical Context

**Language/Version**: Java Standard Edition, сумісна з JDK 8 або новішою

**Primary Dependencies**: Жодних сторонніх бібліотек

**Storage**: Усі дані зберігаються лише в пам'яті під час одного запуску

**Testing**: Ручна перевірка консольного запуску та наявність очікуваних українськомовних повідомлень

**Target Platform**: Консоль операційної системи з встановленим JDK

**Project Type**: Одномодульний консольний Java-застосунок

**Performance Goals**: Завершення автоматичної демонстрації менше ніж за 1 секунду

**Constraints**: Без мережі, баз даних, файлової системи предметних даних, GUI та сторонніх пакетів

**Scale/Scope**: Один демонстраційний сценарій і невелика модель із наявних сутностей

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

- Мінімальна складність: PASS; реалізація обмежена моделлю і консольним сценарієм.
- Єдина відповідальність: PASS за умови відокремлення демонстрації/виводу від предметних класів.
- Імітація операцій: PASS; методи замінюють зовнішню роботу українськими повідомленнями.
- Лише командний рядок: PASS; запуск виконується командами `javac` і `java`.
- Впровадження залежностей: PASS; зв'язки передаються конструкторами або setter-методами.
- Англійські імена та українські пояснення: PASS.
- Текстові UML-діаграми: PASS; існуючі файли `docs` залишаються текстовими.
- Україномовна специфікація: PASS.

**Post-design re-check**:
- Модель даних покриває всі сутності й зв'язки з існуючою UML-діаграмою класів.
- Контракт консольного запуску не вводить зовнішній протокол або інтеграцію.
- Період заморожування і повторне бронювання отримали однозначні правила у моделі й контракті.
- Критерій SC-009 фіксує максимальний час консольної демонстрації — менше ніж 1 секунду.
- Жодне Phase 1-рішення не створює залежності або порушує конституційні обмеження.

## Project Structure

### Documentation (this feature)

```text
specs/002-java-club-prototype/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
└── tasks.md
```

### Source Code (repository root)

```text
src/
└── club/
    ├── ClubParticipant.java
    ├── ClubMember.java
    ├── Instructor.java
    ├── Administrator.java
    ├── IClassSchedule.java
    ├── Membership.java
    ├── Visit.java
    ├── AccessControlSystem.java
    ├── TrainingSession.java
    ├── Hall.java
    └── SportsClubDemo.java

README.md
docs/
├── usecase.puml
├── class.mmd
├── sequence.mmd
├── state.mmd
├── crc.xlsx
├── glossary.md
└── validation-checklist.md
```

**Structure Decision**: Обрано один простий пакет `club`, кожен предметний клас відповідає сутності на діаграмі класів, а `SportsClubDemo` є єдиною точкою консольної демонстрації.

## Complexity Tracking

> Жодного винятку з конституції не передбачено.
