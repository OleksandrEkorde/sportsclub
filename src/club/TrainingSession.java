package club;

import java.time.LocalDateTime;

public class TrainingSession {
    private final String sessionId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final int capacity;
    private final Hall hall;
    private int reservedSeats;

    public TrainingSession(String sessionId, LocalDateTime startTime,
                           LocalDateTime endTime, int capacity, Hall hall) {
        this.sessionId = sessionId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.capacity = capacity;
        this.hall = hall;
    }

    public boolean validate() {
        return sessionId != null && !sessionId.isEmpty()
                && startTime != null && endTime != null
                && startTime.isBefore(endTime)
                && capacity > 0 && hall != null
                && hall.isWithinOpeningHours(startTime, endTime);
    }

    public synchronized boolean reserveSeatIfAvailable() {
        if (reservedSeats >= capacity) {
            return false;
        }
        reservedSeats++;
        hall.registerOccupancy(1);
        return true;
    }

    public int getAvailableSeats() {
        return Math.max(0, capacity - reservedSeats);
    }

    public String getSessionId() {
        return sessionId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Hall getHall() {
        return hall;
    }
}
