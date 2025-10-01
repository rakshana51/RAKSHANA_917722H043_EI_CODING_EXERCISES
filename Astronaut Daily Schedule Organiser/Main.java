import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final TaskFactory factory = new TaskFactory();
    private static final ScheduleManager manager = ScheduleManager.getInstance();

    public static void main(String[] args) {
        // register console notifier
        manager.registerObserver(new ConsoleNotifier());

        System.out.println("=== Astronaut Daily Schedule Organizer ===");
        printHelp();

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\n> ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) continue;
            String[] parts = input.split("\\s+", 2);
            String cmd = parts[0].toLowerCase();
            String rest = parts.length > 1 ? parts[1] : "";

            try {
                switch (cmd) {
                    case "add":
                        // format: add <description> ; <start> ; <end> ; <priority>
                        handleAdd(rest);
                        break;
                    case "remove":
                        handleRemove(rest);
                        break;
                    case "view":
                        handleViewAll();
                        break;
                    case "viewp":
                        handleViewPriority(rest);
                        break;
                    case "edit":
                        // format: edit <existingDescription> ; <newDescription or -> ; <newStart or -> ; <newEnd or -> ; <newPriority or ->
                        handleEdit(rest);
                        break;
                    case "complete":
                        handleComplete(rest);
                        break;
                    case "help":
                        printHelp();
                        break;
                    case "exit":
                        System.out.println("Exiting. Goodbye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Unknown command. Type 'help' for list of commands.");
                }
            } catch (InvalidTimeException | TaskConflictException | TaskNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static void handleAdd(String rest) throws InvalidTimeException, TaskConflictException {
        // expect: desc ; start ; end ; priority
        String[] tokens = splitArgs(rest, 4);
        if (tokens.length < 4) {
            System.out.println("Invalid add format. See 'help'.");
            return;
        }
        String desc = tokens[0].trim();
        String start = tokens[1].trim();
        String end = tokens[2].trim();
        String pri = tokens[3].trim();

        Task task = factory.createTask(desc, start, end, pri);
        manager.addTask(task);
        System.out.println("Task added successfully. No conflicts.");
    }

    private static void handleRemove(String rest) throws TaskNotFoundException {
        if (rest == null || rest.isEmpty()) {
            System.out.println("Usage: remove <task description>");
            return;
        }
        manager.removeTaskByDescription(rest.trim());
        System.out.println("Task removed successfully.");
    }

    private static void handleViewAll() {
        List<Task> tasks = manager.viewAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks scheduled for the day.");
            return;
        }
        int i = 1;
        for (Task t : tasks) {
            System.out.printf("%d. %s\n", i++, t);
        }
    }

    private static void handleViewPriority(String rest) {
        if (rest == null || rest.isEmpty()) {
            System.out.println("Usage: viewp <HIGH|MEDIUM|LOW>");
            return;
        }
        Priority p = Priority.fromString(rest.trim());
        List<Task> tasks = manager.viewTasksByPriority(p);
        if (tasks.isEmpty()) {
            System.out.println("No tasks with priority " + p);
            return;
        }
        int i = 1;
        for (Task t : tasks) {
            System.out.printf("%d. %s\n", i++, t);
        }
    }

    private static void handleEdit(String rest) throws TaskNotFoundException, TaskConflictException, InvalidTimeException {
        String[] tokens = splitArgs(rest, 5);
        if (tokens.length < 5) {
            System.out.println("Invalid edit format. See 'help'.");
            return;
        }
        String existing = tokens[0].trim();
        String newDesc = tokens[1].trim();
        String newStart = tokens[2].trim();
        String newEnd = tokens[3].trim();
        String newPri = tokens[4].trim();

        String nd = newDesc.equals("-") ? null : newDesc;
        LocalTime ns = newStart.equals("-") ? null : LocalTime.parse(newStart);
        LocalTime ne = newEnd.equals("-") ? null : LocalTime.parse(newEnd);
        Priority np = newPri.equals("-") ? null : Priority.fromString(newPri);

        manager.editTask(existing, nd, ns, ne, np);
        System.out.println("Task edited successfully.");
    }

    private static void handleComplete(String rest) throws TaskNotFoundException {
        if (rest == null || rest.isEmpty()) {
            System.out.println("Usage: complete <task description>");
            return;
        }
        manager.markTaskCompleted(rest.trim());
        System.out.println("Task marked as completed.");
    }

    private static String[] splitArgs(String input, int expectedParts) {
        // split by ';' into expectedParts tokens
        if (input == null) return new String[0];
        String[] raw = input.split(";");
        for (int i = 0; i < raw.length; i++) raw[i] = raw[i].trim();
        return raw;
    }

    private static void printHelp() {
        System.out.println("Commands:");
        System.out.println("  add <description> ; <start HH:mm> ; <end HH:mm> ; <priority(HIGH|MEDIUM|LOW)>");
        System.out.println("  remove <description>");
        System.out.println("  view            -> view all tasks sorted by start time");
        System.out.println("  viewp <PRIORITY> -> view tasks filtered by priority");
        System.out.println("  edit <existingDesc> ; <newDesc or -> ; <newStart or -> ; <newEnd or -> ; <newPriority or -> (use '-' to skip)");
        System.out.println("  complete <description>  -> mark task completed");
        System.out.println("  help, exit");
        System.out.println("\nExamples:");
        System.out.println("  add Morning Exercise ; 07:00 ; 08:00 ; HIGH");
        System.out.println("  add Team Meeting ; 09:00 ; 10:00 ; MEDIUM");
        System.out.println("  view");
        System.out.println("  remove Morning Exercise");
        System.out.println("  edit Team Meeting ; Team Sync ; 09:15 ; 10:15 ; MEDIUM");
    }
}

