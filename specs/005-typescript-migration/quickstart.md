# Quickstart

## Prerequisites

- Node.js 26.13.0 або сумісна підтримувана версія Node.js 26
- npm 11.20.0
- Windows/PowerShell або сумісне локальне середовище

## Install

```powershell
npm.cmd install
```

## Run checks

```powershell
npm.cmd run typecheck
npm.cmd test
npm.cmd run test:http
npm.cmd run test:integration
```

Тести створюють тимчасові ізольовані SQLite-файли і не залежать від наявності `data/sportsclub.sqlite`.

## Start locally

```powershell
npm.cmd run dev
```

Відкрити `http://localhost:8080/`.
Локальна база створюється автоматично у `data/sportsclub.sqlite`; теку `data/` не потрібно створювати вручну.

## Verify migration parity

1. Запустити порожню тимчасову або оновлену локальну базу.
2. Перевірити порожній `GET /api/sportsclub`.
3. Створити валідне відвідування через `POST /api/sportsclub`.
4. Повторно відправити той самий `visitId`; очікується відмова дублікату.
5. Змінити `visitDate` через `PUT /api/sportsclub/{id}`; `visitId` не змінюється.
6. Видалити через `DELETE /api/sportsclub/{id}`.
7. Повторно перевірити невідомий `visitId`; очікується 404.
8. Перевірити операції за неактивного Membership; очікується 409.

Порівняння коду відповіді, тіла відповіді та стану БД має виконуватися
проти наведених сценаріїв Java-версії в `legacy-java`.
