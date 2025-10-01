import java.time.LocalTime;
import java.util.*;
import java.util.logging.*;

public class ScheduleManager {
    private static ScheduleManager instance;
    private final List<Task> tasks;
    private final List<ScheduleObserver> observers;
    private final Logger logger;

    // private constructor -> Singleton
    private ScheduleManager() {
        this.tasks = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.logger = Logger.getLogger("AstronautScheduleLogger");
        setupLogger();
    }

    private void setupLogger() {
        try {
            logger.setUseParentHandlers(false);
            Handler console = new ConsoleHandler();
            console.setLevel(Level.ALL);
            logger.addHandler(console);
            // Optional file handler
            Handler fileHandler = new FileHandler("astronaut_schedule.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setLevel(Level.ALL);
        } catch (Exception e) {
            System.err.println("Logger setup failed: " + e.getMessage());
        }
    }

    public static synchronized ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }

    // Observer management
    public void registerObserver(ScheduleObserver obs) {
        observers.add(obs);
    }

    public void unregisterObserver(ScheduleObserver obs) {
        observers.remove(obs);
    }

    private void notifyAdded(Task t) {
        observers.forEach(o -> o.onTaskAdded(t));
    }

    private void notifyRemoved(Task t) {
        observers.forEach(o -> o.onTaskRemoved(t));
    }

    private void notifyConflict(Task existing, Task attempted) {
        observers.forEach(o -> o.onTaskConflict(existing, attempted));
    }

    private void notifyUpdated(Task t) {
        observers.forEach(o -> o.onTaskUpdated(t));
    }

    // Core operations
    public synchronized void addTask(Task task) throws TaskConflictException {
        // check conflicts
        for (Task t : tasks) {
            if (t.overlapsWith(task)) {
                logger.warning("Task conflict detected: " + task.getDescription() + " conflicts with " + t.getDescription());
                notifyConflict(t, task);
                throw new TaskConflictException("Task conflicts with existing task '" + t.getDescription() + "'.");
            }
        }
         for (Task t : tasks) {
    if (t.getDescription().equalsIgnoreCase(task.getDescription())) {
        logger.warning("Duplicate task detected: " + task.getDescription() + " already exists.");
        notifyConflict(t, task);
        throw new TaskConflictException("Task with description '" + task.getDescription() + "' already exists.");
    }
}

        tasks.add(task);
        Collections.sort(tasks);
        logger.info("Task added: " + task.getDescription());
        notifyAdded(task);
    }

    public synchronized void removeTaskByDescription(String description) throws TaskNotFoundException {
        Optional<Task> opt = tasks.stream().filter(t -> t.getDescription().equalsIgnoreCase(description)).findFirst();
        if (!opt.isPresent()) {
            logger.warning("Attempted to remove non-existent task: " + description);
            throw new TaskNotFoundException("Task not found: " + description);
        }
        Task toRemove = opt.get();
        tasks.remove(toRemove);
        logger.info("Task removed: " + toRemove.getDescription());
        notifyRemoved(toRemove);
    }

    public synchronized void editTask(String description, String newDescription, LocalTime newStart, LocalTime newEnd, Priority newPriority) throws TaskNotFoundException, TaskConflictException {
        Task task = tasks.stream().filter(t -> t.getDescription().equalsIgnoreCase(description)).findFirst().orElse(null);
        if (task == null) throw new TaskNotFoundException("Task not found: " + description);

        // create a temp task to validate conflicts (excluding the task being edited)
        Task temp = new Task(task.getId(), newDescription == null ? task.getDescription() : newDescription,
                newStart == null ? task.getStartTime() : newStart,
                newEnd == null ? task.getEndTime() : newEnd,
                newPriority == null ? task.getPriority() : newPriority);

        for (Task t : tasks) {
            if (t.equals(task)) continue; // skip self
            if (t.overlapsWith(temp)) {
                logger.warning("Edit would cause conflict: " + temp.getDescription() + " with " + t.getDescription());
                notifyConflict(t, temp);
                throw new TaskConflictException("Edit would cause conflict with existing task '" + t.getDescription() + "'.");
            }
        }

        // apply changes
        if (newDescription != null) task.setDescription(newDescription);
        if (newStart != null) task.setStartTime(newStart);
        if (newEnd != null) task.setEndTime(newEnd);
        if (newPriority != null) task.setPriority(newPriority);

        Collections.sort(tasks);
        logger.info("Task edited: " + task.getDescription());
        notifyUpdated(task);
    }

    public synchronized List<Task> viewAllTasks() {
        return Collections.unmodifiableList(new ArrayList<>(tasks));
    }

    public synchronized List<Task> viewTasksByPriority(Priority p) {
        List<Task> result = new ArrayList<>();
        for (Task t : tasks) {
            if (t.getPriority() == p) result.add(t);
        }
        return result;
    }

    public synchronized void markTaskCompleted(String description) throws TaskNotFoundException {
        Task task = tasks.stream().filter(t -> t.getDescription().equalsIgnoreCase(description)).findFirst().orElse(null);
        if (task == null) throw new TaskNotFoundException("Task not found: " + description);
        task.setCompleted(true);
        logger.info("Task marked completed: " + task.getDescription());
        notifyUpdated(task);
    }

    // helper for testing/conflicts
    public synchronized Optional<Task> findConflict(Task newTask) {
        return tasks.stream().filter(t -> t.overlapsWith(newTask)).findFirst();
    }
}
