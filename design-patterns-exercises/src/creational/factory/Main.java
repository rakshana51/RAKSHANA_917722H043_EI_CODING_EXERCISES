package creational.factory;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Logger.getLogger("").setLevel(java.util.logging.Level.INFO);
        Scanner sc = new Scanner(System.in);

        boolean running = true;
        while (running) {
            System.out.println("\nChoose model type (GPT, BERT, VISION) or type 'exit':");
            String type = sc.nextLine().trim();
            if (type.equalsIgnoreCase("exit")) {
                running = false;
                continue;
            }

            System.out.println("Enter input text for prediction:");
            String input = sc.nextLine();

            try {
                AIModel model = ModelFactory.create(type.toUpperCase());
                logger.info(() -> "Created " + model.modelName() + " -> Prediction: " + model.predict(input));
            } catch (Exception e) {
                System.out.println("⚠ Error: " + e.getMessage());
            }
        }

        sc.close();
        logger.info("Factory demo finished.");
    }
}
