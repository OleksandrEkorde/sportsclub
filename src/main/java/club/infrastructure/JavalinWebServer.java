package club.infrastructure;

import club.sportsclubController;
import club.sportsclubWebView;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.javalin.Javalin;
import io.javalin.json.JavalinJackson;

public class JavalinWebServer implements WebServer {
    private final ObjectMapper objectMapper = new ObjectMapper();
    public record VisitRequest(String visitId, String visitDate) {
    }

    @Override
    public void start(sportsclubController controller, int port) {
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public");
            config.jsonMapper(new JavalinJackson(objectMapper, false));
        });

        app.get("/api/sportsclub", ctx ->
                writeResponse(ctx, controller.read()));

        app.post("/api/sportsclub", ctx -> {
            try {
                VisitRequest body = ctx.bodyAsClass(VisitRequest.class);
                sportsclubWebView.WebResponse response = controller.add(
                        body.visitId(),
                        body.visitDate());
                writeResponse(ctx, response);
            } catch (Exception exception) {
                writeResponse(ctx, controller.add(null, null));
            }
        });

        app.put("/api/sportsclub/{id}", ctx -> {
            try {
                VisitRequest body = ctx.bodyAsClass(VisitRequest.class);
                writeResponse(ctx, controller.update(
                        ctx.pathParam("id"),
                        body.visitDate()));
            } catch (Exception exception) {
                writeResponse(ctx, controller.update(ctx.pathParam("id"), null));
            }
        });

        app.delete("/api/sportsclub/{id}", ctx ->
                writeResponse(ctx, controller.delete(ctx.pathParam("id"))));

        app.start(port);
        Runtime.getRuntime().addShutdownHook(new Thread(app::stop));
    }

    private void writeResponse(io.javalin.http.Context ctx,
                               sportsclubWebView.WebResponse response) throws Exception {
        ctx.status(response.status());
        ctx.contentType("application/json");
        ctx.result(objectMapper.writeValueAsString(response.data()));
    }
}
