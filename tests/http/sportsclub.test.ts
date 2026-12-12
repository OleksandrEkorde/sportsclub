import { describe, expect, it } from "vitest";
import request from "supertest";
import fs from "node:fs";
import os from "node:os";
import path from "node:path";
import { compose } from "../../src/app/composition.js";
import { Membership } from "../../src/domain/Membership.js";

function createComposedDatabase(prefix: string, membership = Membership.active()) {
  const directory = fs.mkdtempSync(path.join(os.tmpdir(), prefix));
  return compose(path.join(directory, "visits.sqlite"), membership);
}

describe("Sports Club HTTP API", () => {
  it("GET повертає порожній масив та HTTP 200", async () => {
    const composed = createComposedDatabase("sportsclub-get-empty-");
    const response = await request(composed.server.getApp()).get("/api/sportsclub");
    expect(response.status).toBe(200);
    expect(response.body).toEqual([]);
    composed.persistence.close();
  });

  it("GET повертає масив відвідувань з visitId і visitDate та HTTP 200", async () => {
    const composed = createComposedDatabase("sportsclub-get-list-");
    await request(composed.server.getApp()).post("/api/sportsclub").send({
      visitId: "V1",
      visitDate: "2026-12-12"
    });
    const response = await request(composed.server.getApp()).get("/api/sportsclub");
    expect(response.status).toBe(200);
    expect(response.body).toEqual([{ visitId: "V1", visitDate: "2026-12-12" }]);
    composed.persistence.close();
  });

  it("POST повертає успіх 201 з канонічним JSON-повідомленням", async () => {
    const composed = createComposedDatabase("sportsclub-post-success-");
    const response = await request(composed.server.getApp()).post("/api/sportsclub").send({
      visitId: "V1",
      visitDate: "2026-12-12"
    });
    expect(response.status).toBe(201);
    expect(response.body).toEqual({ message: "Відвідування успішно додано." });
    composed.persistence.close();
  });

  it("POST повертає відмову 400 для некоректних даних", async () => {
    const composed = createComposedDatabase("sportsclub-post-invalid-");
    const response = await request(composed.server.getApp()).post("/api/sportsclub").send({
      visitId: "",
      visitDate: "invalid"
    });
    expect(response.status).toBe(400);
    expect(response.body).toEqual({
      message: "Дані не пройшли перевірку: visitId і visitDate є обов'язковими."
    });
    composed.persistence.close();
  });

  it("POST повертає відмову 400 для повторного visitId", async () => {
    const composed = createComposedDatabase("sportsclub-post-duplicate-");
    await request(composed.server.getApp()).post("/api/sportsclub").send({
      visitId: "V1",
      visitDate: "2026-12-12"
    });
    const response = await request(composed.server.getApp()).post("/api/sportsclub").send({
      visitId: "V1",
      visitDate: "2026-12-13"
    });
    expect(response.status).toBe(400);
    expect(response.body).toEqual({
      message: "Дані не пройшли перевірку: visitId не може повторюватися."
    });
    composed.persistence.close();
  });

  it("POST повертає відмову 409 для неактивного Membership", async () => {
    const composed = createComposedDatabase("sportsclub-post-inactive-", Membership.inactive());
    const response = await request(composed.server.getApp()).post("/api/sportsclub").send({
      visitId: "V1",
      visitDate: "2026-12-12"
    });
    expect(response.status).toBe(409);
    expect(response.body).toEqual({
      message: "Зміну відвідувань заборонено: абонемент не активний."
    });
    composed.persistence.close();
  });

  it("PUT повертає успіх 200 з канонічним JSON-повідомленням", async () => {
    const composed = createComposedDatabase("sportsclub-put-success-");
    await request(composed.server.getApp()).post("/api/sportsclub").send({
      visitId: "V1",
      visitDate: "2026-12-12"
    });
    const response = await request(composed.server.getApp()).put("/api/sportsclub/V1").send({
      visitDate: "2026-12-14"
    });
    expect(response.status).toBe(200);
    expect(response.body).toEqual({ message: "Відвідування успішно виправлено." });
    composed.persistence.close();
  });

  it("PUT повертає відмову 400 для некоректної дати", async () => {
    const composed = createComposedDatabase("sportsclub-put-invalid-");
    const response = await request(composed.server.getApp()).put("/api/sportsclub/V1").send({
      visitDate: "invalid"
    });
    expect(response.status).toBe(400);
    expect(response.body).toEqual({
      message: "Дані не пройшли перевірку: visitDate має бути датою у форматі YYYY-MM-DD."
    });
    composed.persistence.close();
  });

  it("PUT повертає відмову 404 для невідомого visitId", async () => {
    const composed = createComposedDatabase("sportsclub-put-missing-");
    const response = await request(composed.server.getApp()).put("/api/sportsclub/MISSING").send({
      visitDate: "2026-12-14"
    });
    expect(response.status).toBe(404);
    expect(response.body).toEqual({ message: "Об'єкт не знайдено." });
    composed.persistence.close();
  });

  it("PUT повертає відмову 409 для неактивного Membership", async () => {
    const composed = createComposedDatabase("sportsclub-put-inactive-", Membership.inactive());
    const response = await request(composed.server.getApp()).put("/api/sportsclub/V1").send({
      visitDate: "2026-12-14"
    });
    expect(response.status).toBe(409);
    expect(response.body).toEqual({
      message: "Зміну відвідувань заборонено: абонемент не активний."
    });
    composed.persistence.close();
  });

  it("DELETE повертає успіх 200 з канонічним JSON-повідомленням", async () => {
    const composed = createComposedDatabase("sportsclub-delete-success-");
    await request(composed.server.getApp()).post("/api/sportsclub").send({
      visitId: "V1",
      visitDate: "2026-12-12"
    });
    const response = await request(composed.server.getApp()).delete("/api/sportsclub/V1");
    expect(response.status).toBe(200);
    expect(response.body).toEqual({ message: "Відвідування успішно видалено." });
    composed.persistence.close();
  });

  it("DELETE повертає відмову 404 для невідомого visitId", async () => {
    const composed = createComposedDatabase("sportsclub-delete-missing-");
    const response = await request(composed.server.getApp()).delete("/api/sportsclub/MISSING");
    expect(response.status).toBe(404);
    expect(response.body).toEqual({ message: "Об'єкт не знайдено." });
    composed.persistence.close();
  });

  it("DELETE повертає відмову 409 для неактивного Membership", async () => {
    const composed = createComposedDatabase("sportsclub-delete-inactive-", Membership.inactive());
    const response = await request(composed.server.getApp()).delete("/api/sportsclub/V1");
    expect(response.status).toBe(409);
    expect(response.body).toEqual({
      message: "Зміну відвідувань заборонено: абонемент не активний."
    });
    composed.persistence.close();
  });
});
