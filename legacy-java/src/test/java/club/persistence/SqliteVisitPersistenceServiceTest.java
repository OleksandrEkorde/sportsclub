package club.persistence;

import club.Visit;
import org.junit.jupiter.api.Test;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SqliteVisitPersistenceServiceTest {
    @Test
    void savesAndReadsVisitAttributes() throws Exception {
        Path database = Files.createTempDirectory("sportsclub-test").resolve("sportsclub.db");
        SqliteVisitPersistenceService service = new SqliteVisitPersistenceService(database);

        service.save(new Visit("visit-001", LocalDate.of(2026, 12, 11), null, null));
        service.save(new Visit("visit-001", LocalDate.of(2026, 12, 11), null, null));

        List<Visit> visits = service.findAll();
        assertEquals(2, visits.size());
        assertEquals("visit-001", visits.get(0).getVisitId());
        assertEquals(LocalDate.of(2026, 12, 11), visits.get(0).getVisitDate());
        assertTrue(Files.exists(database));
    }
}
