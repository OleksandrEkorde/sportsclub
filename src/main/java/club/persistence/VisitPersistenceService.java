package club.persistence;

import club.Visit;
import java.util.List;

public interface VisitPersistenceService {
    void save(Visit visit);
    List<Visit> findAll();
    Visit findById(String visitId);
    boolean update(String visitId, Visit visit);
    boolean delete(String visitId);
}
