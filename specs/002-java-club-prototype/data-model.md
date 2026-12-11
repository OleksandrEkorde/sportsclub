# Модель даних прототипу

## ClubParticipant

- Атрибути: `participantId`, `name`
- Поведінка: абстрактний `getRole()`
- Зв'язки: базовий тип для `ClubMember`, `Instructor`, `Administrator`

## ClubMember

- Атрибути успадковані від `ClubParticipant`
- Операції: придбання абонемента, заморожування, бронювання
- Правило: не можна повторно бронювати те саме заняття
- Зв'язки: має 0..* `Membership`, створює 0..* `Visit`, бронює `TrainingSession`

## Instructor

- Операції: створює й перевіряє `TrainingSession`, оновлює розклад
- Зв'язки: реалізує `IClassSchedule`, створює `TrainingSession`

## Administrator

- Операції: переглядає заповненість залу та розклад
- Зв'язки: реалізує `IClassSchedule`, перевіряє `Hall`, переглядає `TrainingSession`

## Membership

- Атрибути: `membershipId`, `startDate`, `endDate`, `state`, `accessControlSystem`
- Стани: `Inactive`, `Active`, `Frozen`, `Expired`, `Cancelled`
- Переходи:
  - `Inactive -> Active` після підтвердження придбання
  - `Active -> Frozen` для валідного періоду
  - `Frozen -> Active` після реактивації
  - `Active -> Expired` після завершення строку
- Методи: `freeze(startDate, endDate)`, `freeze(days)`, `reactivate()`, фінальний `validate()`

## TrainingSession

- Атрибути: `sessionId`, `startTime`, `endTime`, `capacity`, `hall`
- Правила: час у межах роботи залу, місткість більша за нуль
- Операція: атомарна перевірка й резервування місця
- Зв'язок: належить 1 залу і реєструє 0..* `Visit`

## Hall

- Атрибути: `hallId`, `name`, `maxCapacity`
- Операції: поточна заповненість, доступні місця, перевірка робочого часу

## Visit

- Атрибути: `visitId`, `visitDate`
- Зв'язки: належить `TrainingSession`, створюється `ClubMember`, фіксується `Membership`

## AccessControlSystem

- Операції: перевіряє доступ члена й абонемента, фіксує грант доступу через `Visit`
- Зв'язки: перевіряється або викликається `Membership`

## IClassSchedule

- Операції: `viewSchedule()` і `updateSchedule(session)`
- Реалізується трьома дійовими ролями предметної області
