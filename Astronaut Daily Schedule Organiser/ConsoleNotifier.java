public class ConsoleNotifier implements ScheduleObserver {
@Override
public void onTaskAdded(Task task) {
System.out.println("[NOTIFY] Task added: " + task.getDescription());
}


@Override
public void onTaskRemoved(Task task) {
System.out.println("[NOTIFY] Task removed: " + task.getDescription());
}


@Override
public void onTaskConflict(Task existing, Task attempted) {
System.out.printf("[CONFLICT] New task '%s' conflicts with existing task '%s'.\n", attempted.getDescription(), existing.getDescription());
}


@Override
public void onTaskUpdated(Task task) {
System.out.println("[NOTIFY] Task updated: " + task.getDescription());
}
}