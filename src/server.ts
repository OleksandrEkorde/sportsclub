import { compose } from "./app/composition.js";

const composed = compose();

await composed.server.start(8080);
console.log("Sports Club server started at http://localhost:8080");
