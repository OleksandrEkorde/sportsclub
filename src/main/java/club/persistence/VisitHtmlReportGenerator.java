package club.persistence;

import club.Visit;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public class VisitHtmlReportGenerator {
    private final Path reportPath;

    public VisitHtmlReportGenerator() {
        this(Path.of("target", "visits.html"));
    }

    VisitHtmlReportGenerator(Path reportPath) {
        this.reportPath = reportPath;
    }

    public void generate(List<Visit> visits) {
        try {
            Files.createDirectories(reportPath.getParent());
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>\n<html lang=\"uk\">\n<head>\n")
                    .append("<meta charset=\"UTF-8\">\n")
                    .append("<title>Відвідування Sports Club</title>\n")
                    .append("</head>\n<body>\n")
                    .append("<h1>Відвідування Sports Club</h1>\n")
                    .append("<table border=\"1\">\n")
                    .append("<thead><tr><th>visitId</th><th>visitDate</th></tr></thead>\n")
                    .append("<tbody>\n");

            if (visits == null || visits.isEmpty()) {
                html.append("<tr><td colspan=\"2\">Немає збережених відвідувань</td></tr>\n");
            } else {
                visits.stream()
                        .sorted(Comparator.comparing(Visit::getVisitId))
                        .forEach(visit -> html.append("<tr><td>")
                                .append(escapeHtml(visit.getVisitId()))
                                .append("</td><td>")
                                .append(escapeHtml(visit.getVisitDate().toString()))
                                .append("</td></tr>\n"));
            }
            html.append("</tbody>\n</table>\n</body>\n</html>\n");
            Files.writeString(reportPath, html, StandardCharsets.UTF_8);
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Не вдалося створити HTML-файл " + reportPath, exception);
        }
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }
}
