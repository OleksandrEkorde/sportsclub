package club.persistence;

import club.Visit;
import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class VisitHtmlReportGeneratorTest {
    @Test
    void generatesSortedVisitTableAndEmptyState() throws Exception {
        Path report = Files.createTempDirectory("sportsclub-html").resolve("visits.html");
        VisitHtmlReportGenerator generator = new VisitHtmlReportGenerator(report);

        generator.generate(List.of(
                new Visit("visit-002", LocalDate.of(2026, 12, 12), null, null),
                new Visit("visit-001", LocalDate.of(2026, 12, 11), null, null)));

        String html = Files.readString(report, StandardCharsets.UTF_8);
        assertTrue(html.indexOf("visit-001") < html.indexOf("visit-002"));
        assertTrue(html.contains("visitDate"));

        generator.generate(List.of());
        html = Files.readString(report, StandardCharsets.UTF_8);
        assertTrue(html.contains("Немає збережених відвідувань"));
    }
}
