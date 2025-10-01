package creational.prototype;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Logger.getLogger("").setLevel(java.util.logging.Level.INFO);
        Scanner sc = new Scanner(System.in);

        // Create base template
        Warrior base = new Warrior("BaseWarrior", 100, 15);
        logger.info("Base template created: " + base.info());

        boolean running = true;
        while (running) {
            System.out.println("Enter new player name and hp modifier (or type 'exit'): ");
            String line = sc.nextLine().trim();

            if (line.equalsIgnoreCase("exit")) {
                running = false;
                continue;
            }

            String[] parts = line.split("\\s+");
            if (parts.length == 2) {
                try {
                    String name = parts[0];
                    int hpMod = Integer.parseInt(parts[1]);

                    // clone and customize
                    GameCharacter clone = base.cloneCharacter();
                    ((Warrior) clone).customize(name, hpMod);

                    logger.info("New character created: " + clone.info());
                } catch (NumberFormatException e) {
                    System.out.println("⚠ Please enter a valid number for hp modifier.");
                }
            } else {
                System.out.println("⚠ Format: <Name> <hpModifier>");
            }
        }

        sc.close();
        logger.info("Prototype demo finished.");
    }
}
