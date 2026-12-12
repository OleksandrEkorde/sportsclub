# CRC-картки TypeScript-модулів

| Клас | Обов'язки | Співвиконавці |
|---|---|---|
| `Visit` | Валідація і зберігання атрибутів відвідування `visitId`, `visitDate` | `VisitService` |
| `Membership` | Визначення активного або неактивного стану абонемента | `AccessControlSystem`, `ClubMember` |
| `AccessControlSystem` | Перевірка права на додавання, виправлення або видалення відвідування | `Membership`, `VisitService` |
| `VisitService` | Координація предметних CRUD-правил і предметних відмов | `Visit`, `AccessControlSystem`, `VisitPersistenceService`, `OperationResult` |
| `OperationResult` | Представлення успіху або предметної відмови без HTTP-коду | `VisitService`, `SportsclubWebView` |
| `VisitPersistenceService` | Контракт читання і зміни відвідувань без Express і HTTP | `SqliteVisitPersistenceService`, `VisitService` |
| `SqliteVisitPersistenceService` | Виконання SQL і ізоляція локального SQLite-сховища | `VisitPersistenceService`, `Visit` |
| `SportsclubController` | Перетворення вхідних даних у предметні виклики | `VisitService` |
| `SportsclubWebView` | Перетворення предметного результату у HTTP-код і JSON | `OperationResult`, `Visit` |
| `WebServer` | Контракт запуску й зупинки вебсервера | `ExpressWebServer` |
| `ExpressWebServer` | Реєстрація HTTP-маршрутів, JSON і статичних файлів | `SportsclubController`, `SportsclubWebView`, Express |
| `composition.ts` | Ручна композиція предметних сервісів, persistence і Express | Усі основні реалізації |
