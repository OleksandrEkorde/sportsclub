# Phase 0: Дослідження реалізації

## Рішення

### Maven і JDK

- **Decision**: Використати JDK 21, Maven 3.9.11 і плагін компілятора Maven із `release=21`.
- **Rationale**: JDK 21 є LTS-вимогою, а Maven забезпечує відтворюване збирання й запуск.
- **Alternatives considered**: Системний `javac` або JDK 26; відхилені через вимогу JDK 21.

### Залежність збереження

- **Decision**: Додати інтерфейс `VisitPersistenceService`, реалізацію `SqliteVisitPersistenceService`
  і прив'язати її в окремому модулі Guice.
- **Rationale**: Доменний клас `Membership` залежить лише від предметної абстракції, а SQL
  залишиться в окремому інфраструктурному класі.
- **Alternatives considered**: Пряме з'єднання JDBC у `Membership`; відхилено через порушення SRP і DIP.

### Впровадження залежності

- **Decision**: Constructor Injection: поле `final` у `Membership`, конструктор із `@Inject`
  з `jakarta.inject.Inject`.
- **Rationale**: Guice 7 підтримує jakarta injector API і гарантує незмінність залежності.
- **Alternatives considered**: Setter Injection; не обрано, бо вирішено зафіксувати конструкторну ін'єкцію.

### SQLite

- **Decision**: Використати `org.xerial:sqlite-jdbc`, файл `target/sportsclub.db`,
  таблицю `visits(visitId TEXT, visitDate TEXT)`.
- **Rationale**: Формат відповідає двом атрибутам `Visit`, а текстові ISO-дати `YYYY-MM-DD`
  спрощують читання і HTML-вивід.
- **Alternatives considered**: Копіювати інші атрибути; відхилено за уточненим форматом даних.

### Повторне збереження

- **Decision**: Додавати новий рядок при кожному успішному виконанні сценарію без унікального
  обмеження на `visitId`.
- **Rationale**: Попередні записи мають залишатися, а повторний запуск має доповнювати журнал.
- **Alternatives considered**: Ігнорувати дублікат або оновлювати рядок; відхилено уточненням користувача.

### Вебсторінка

- **Decision**: Зчитати рядки з SQLite після сценарію, відсортувати за `visitId`,
  записати HTML у `target/visits.html`.
- **Rationale**: Сторінка є перевірюваним статичним представленням фактичних даних БД.
- **Alternatives considered**: Підключення сервера або JavaScript-читання БД; відхилено вимогами локального прототипу.
