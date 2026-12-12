import fs from "node:fs";
import os from "node:os";
import path from "node:path";
import request from "supertest";
import { describe, it, expect } from "vitest";
import { compose } from "../../src/app/composition.js";
import { Membership } from "../../src/domain/Membership.js";
import { Visit } from "../../src/domain/Visit.js";

type Fixture = {
  name: string;
  method: "GET" | "POST" | "PUT" | "DELETE";
  route: string;
  initialDatabase: Array<{ visitId: string; visitDate: string }>;
  requestBody: unknown;
  expectedStatus: number;
  expectedBody: unknown;
  finalDatabase: Array<{ visitId: string; visitDate: string }>;
};

const fixturesDirectory = path.resolve(process.cwd(), "tests/fixtures/java-parity");
const fixtures = fs.readdirSync(fixturesDirectory)
  .filter((file) => file.endsWith(".json"))
  .map((file) => JSON.parse(fs.readFileSync(path.join(fixturesDirectory, file), "utf8")) as Fixture);

describe("Java parity fixtures", () => {
  for (const fixture of fixtures) {
    it(fixture.name, async () => {
      const directory = fs.mkdtempSync(path.join(os.tmpdir(), "sportsclub-fixture-"));
      const membership = fixture.name.includes("inactive") ? Membership.inactive() : Membership.active();
      const composed = compose(path.join(directory, "fixture.sqlite"), membership);

      for (const visit of fixture.initialDatabase) {
        composed.persistence.save(new Visit(visit.visitId, visit.visitDate));
      }

      let call = request(composed.server.getApp())[fixture.method.toLowerCase() as "get" | "post" | "put" | "delete"](fixture.route);
      if (fixture.requestBody !== null) call = call.send(fixture.requestBody);
      const response = await call;

      expect(response.status).toBe(fixture.expectedStatus);
      expect(response.body).toEqual(fixture.expectedBody);
      expect(composed.persistence.findAll().map((visit) => ({
        visitId: visit.visitId,
        visitDate: visit.visitDate
      }))).toEqual(fixture.finalDatabase);

      composed.persistence.close();
    });
  }
});
