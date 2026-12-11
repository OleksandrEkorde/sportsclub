# Implementation Plan: Збереження даних Sports Club через SQLite і Guice

**Branch**: `003-sqlite-guice-persistence`
**Date**: 2026-12-11
**Spec**: `specs/003-sqlite-guice-persistence/spec.md`

## Summary

Доповнити консольний прототип Maven-збиранням JDK 21, локальним збереженням атрибутів
`Visit` у SQLite та статичною HTML-таблицею. Google Guice має впроваджувати залежність
сервісу збереження у `Membership` через конструктор із `final`-полем і `@Inject`.
Реалізація має створювати БД `target/sportsclub.db` та HTML `target/visits.html`.

## Technical Context

**Language/Version**: Java 21

**Primary Dependencies**: Maven 3.9.11, Google Guice 7.0.0, sqlite-jdbc

**Storage**: Локальний файл SQLite `target/sportsclub.db`

**Testing**: Maven Surefire, JUnit 5

**Target Platform**: Windows/Linux/macOS із локальною командною оболонкою

**Project Type**: Maven-консольний застосунок із локальним SQLite та статичним HTML

**Performance Goals**: Низькі обсяги демонстраційних записів; додаткові цілі продуктивності не потрібні

**Constraints**: Без зовнішнього сервера БД, вебсервера і мережі

**Scale/Scope**: Навчальний прототип із одним доменно-інфраструктурним впровадженням залежності

## Constitution Check

**Gate: Before Phase 0**

- Мінімальна складність — нові класи створюються лише для межі збереження та HTML-виводу.
- Єдина відповідальність — SQL-запити знаходяться тільки в реалізації сервісу збереження.
- Впровадження залежностей — `Membership` отримує інтерфейс через конструктор із `final`-полем
  і анотацією `jakarta.inject.Inject`, сумісною з Guice 7.
- Помилки створення або читання SQLite-файлу та створення HTML-файлу мають передаватися як зрозумілі повідомлення процесу запуску.
- Maven — вихідні класи мають стандартну структуру `src/main/java`, тестові — `src/test/java`.
- Потрібні артефакти — БД `target/sportsclub.db`, HTML `target/visits.html`.

Результат gate: pass без винятків.

## Constitution Check після Phase 1

- Дизайн зберігає SRP: предметні класи не містять SQL або генерації HTML.
- Питання персистентності винесені в інтерфейс і реалізацію сервісу.
- Конструкторна впровадженість залежності є перевірюваною в модулі Guice.
- Дизайн не вводить мережу, вебсервер або зовнішню БД.
- Документація, дані та контракти залишаються українською, а імена коду — англійською.

Результат повторної перевірки: pass.

## Project Structure

### Documentation

```text
specs/003-sqlite-guice-persistence/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
└── tasks.md
```

### Source Code

```text
pom.xml
src/main/java/club/
├── domain classes
├── persistence/
└── SportsClubDemo.java
src/test/java/club/
target/
├── sportsclub.db
└── visits.html
docs/
├── class.mmd
└── sequence.mmd
```

**Structure Decision**: Використати стандартну Maven-структуру в корені репозиторію.
Існуючі пакети і класи предметної області зберігатимуться в пакеті `club` під `src/main/java`.
Інфраструктура збереження виділяється в окремий підпакет і модуль Guice.

## Complexity Tracking

Порушень конституційних gates немає. Таблиця винятків не потрібна.
