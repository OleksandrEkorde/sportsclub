package club;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Hall {
    private final String hallId;
    private final String name;
    private final int maxCapacity;
    private final List<TrainingSession> sessions = new ArrayList<TrainingSession>();
    private int occupancy;

    public Hall(String hallId, String name, int maxCapacity) {
        this.hallId = hallId;
        this.name = name;
        this.maxCapacity = maxCapacity;
    }

    public void addSession(TrainingSession session) {
        sessions.add(session);
    }

    public boolean isWithinOpeningHours(LocalDateTime startTime, LocalDateTime endTime) {
        return startTime.getHour() >= 8 && endTime.getHour() <= 22;
    }

    public void registerOccupancy(int seats) {
        occupancy = Math.min(maxCapacity, occupancy + seats);
    }

    public int getOccupancy() {
        return occupancy;
    }

    public int getAvailableSeats() {
        return Math.max(0, maxCapacity - occupancy);
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public String getName() {
        return name;
    }

    public String getHallId() {
        return hallId;
    }

    public List<TrainingSession> getSessions() {
        return new ArrayList<TrainingSession>(sessions);
    }
}
