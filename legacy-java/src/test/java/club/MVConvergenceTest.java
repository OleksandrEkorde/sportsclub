package club;

import club.persistence.VisitPersistenceService;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class MVConvergenceTest {
    @Test
    void invalidVisitDateIsRejectedByModel() {
        Membership membership = new Membership(new InMemoryVisitPersistenceService());
        membership.initialize(
                "MS-001",
                LocalDate.now(),
                LocalDate.now().plusMonths(1),
                new AccessControlSystem());
        membership.activate();

        Membership.OperationResult result =
                membership.addVisit("V-001", "not-a-date");

        assertFalse(result.success());
        assertEquals(Membership.OperationFailure.INVALID_DATA, result.failure());
    }

    private static final class InMemoryVisitPersistenceService
            implements VisitPersistenceService {
        private final List<Visit> visits = new ArrayList<>();

        @Override
        public void save(Visit visit) {
            visits.add(visit);
        }

        @Override
        public List<Visit> findAll() {
            return List.copyOf(visits);
        }

        @Override
        public Visit findById(String visitId) {
            return visits.stream()
                    .filter(visit -> visit.getVisitId().equals(visitId))
                    .findFirst()
                    .orElse(null);
        }

        @Override
        public boolean update(String visitId, Visit visit) {
            return false;
        }

        @Override
        public boolean delete(String visitId) {
            return false;
        }
    }
}
