import java.time.LocalTime;
import java.util.UUID;

public class TaskFactory {
    // Factory to create Task objects. Can be extended to create different task subtypes.
    public Task createTask(String description, String startTimeStr, String endTimeStr, String priorityStr) throws InvalidTimeException {
        LocalTime start = parseTime(startTimeStr);
        LocalTime end = parseTime(endTimeStr);
        if (!start.isBefore(end)) {
            throw new InvalidTimeException("Start time must be before end time.");
        }
        Priority p = Priority.fromString(priorityStr);
        String id = UUID.randomUUID().toString();
        return new Task(id, description, start, end, p);
    }

    private LocalTime parseTime(String timeStr) throws InvalidTimeException {
        try {
            return LocalTime.parse(timeStr);
        } catch (Exception e) {
            throw new InvalidTimeException("Invalid time format. Use HH:mm (00:00 - 23:59).", e);
        }
    }
}