package structural.decorator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter base module name:");
        String moduleName = sc.nextLine().trim();
        CourseModule module = new BaseModule(moduleName);

        boolean running = true;
        while (running) {
            System.out.println("\nChoose feature to add (video, quiz, assignment) or 'done':");
            String choice = sc.nextLine().trim().toLowerCase();

            switch (choice) {
                case "video":
                    module = new VideoContent(module);
                    break;
                case "quiz":
                    module = new Quiz(module);
                    break;
                case "assignment":
                    module = new Assignment(module);
                    break;
                case "done":
                    running = false;
                    continue;
                default:
                    System.out.println("⚠ Invalid choice");
                    continue;
            }

            System.out.println("Current module rendering:\n" + module.render());
        }

        System.out.println("\nFinal module:\n" + module.render());
        sc.close();
    }
}
