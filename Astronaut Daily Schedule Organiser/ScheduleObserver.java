public interface ScheduleObserver {
void onTaskAdded(Task task);
void onTaskRemoved(Task task);
void onTaskConflict(Task existing, Task attempted);
void onTaskUpdated(Task task);
}