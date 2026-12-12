package club.persistence;

import club.Visit;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SqliteVisitPersistenceService implements VisitPersistenceService {
    private final Path databasePath;

    public SqliteVisitPersistenceService() {
        this(Path.of("target", "sportsclub.db"));
    }

    SqliteVisitPersistenceService(Path databasePath) {
        this.databasePath = databasePath;
    }

    @Override
    public void save(Visit visit) {
        if (visit == null) {
            throw new IllegalArgumentException("Visit не задано.");
        }
        try {
            initializeDatabase();
            try (Connection connection = openConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "INSERT INTO visits (visitId, visitDate) VALUES (?, ?)")) {
                statement.setString(1, visit.getVisitId());
                statement.setString(2, visit.getVisitDate().toString());
                statement.executeUpdate();
            }
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Не вдалося зберегти Visit у SQLite-файл " + databasePath, exception);
        }
    }

    @Override
    public List<Visit> findAll() {
        try {
            initializeDatabase();
            List<Visit> visits = new ArrayList<>();
            try (Connection connection = openConnection();
                 Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(
                         "SELECT visitId, visitDate FROM visits ORDER BY visitId ASC")) {
                while (resultSet.next()) {
                    visits.add(new Visit(
                            resultSet.getString("visitId"),
                            LocalDate.parse(resultSet.getString("visitDate")),
                            null,
                            null));
                }
            }
            return visits;
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Не вдалося прочитати SQLite-файл " + databasePath, exception);
        }
    }

    @Override
    public Visit findById(String visitId) {
        try {
            initializeDatabase();
            try (Connection connection = openConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "SELECT visitId, visitDate FROM visits WHERE visitId = ?")) {
                statement.setString(1, visitId);
                try (ResultSet resultSet = statement.executeQuery()) {
                    if (!resultSet.next()) {
                        return null;
                    }
                    return new Visit(
                            resultSet.getString("visitId"),
                            LocalDate.parse(resultSet.getString("visitDate")),
                            null,
                            null);
                }
            }
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Не вдалося знайти Visit у SQLite-файл " + databasePath, exception);
        }
    }

    @Override
    public boolean update(String visitId, Visit visit) {
        try {
            initializeDatabase();
            try (Connection connection = openConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "UPDATE visits SET visitDate = ? WHERE visitId = ?")) {
                statement.setString(1, visit.getVisitDate().toString());
                statement.setString(2, visitId);
                return statement.executeUpdate() > 0;
            }
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Не вдалося виправити Visit у SQLite-файл " + databasePath, exception);
        }
    }

    @Override
    public boolean delete(String visitId) {
        try {
            initializeDatabase();
            try (Connection connection = openConnection();
                 PreparedStatement statement = connection.prepareStatement(
                         "DELETE FROM visits WHERE visitId = ?")) {
                statement.setString(1, visitId);
                return statement.executeUpdate() > 0;
            }
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Не вдалося видалити Visit із SQLite-файлу " + databasePath, exception);
        }
    }

    private void initializeDatabase() throws Exception {
        Files.createDirectories(databasePath.getParent());
        try (Connection connection = openConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS visits ("
                            + "visitId TEXT NOT NULL, "
                            + "visitDate TEXT NOT NULL"
                            + ")");
        }
    }

    private Connection openConnection() throws Exception {
        return DriverManager.getConnection("jdbc:sqlite:" + databasePath.toAbsolutePath());
    }
}
