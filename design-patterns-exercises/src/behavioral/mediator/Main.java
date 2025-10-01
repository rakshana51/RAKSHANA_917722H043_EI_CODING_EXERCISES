package behavioral.mediator;

import java.util.concurrent.*;
import java.util.logging.*;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        // configure logger
        Logger root = Logger.getLogger("");
        root.setLevel(Level.INFO);

        HealthcareMediator mediator = new HealthcareMediator();
        HeartSensor heart = new HeartSensor("heart-1", mediator);
        GlucoseSensor glu = new GlucoseSensor("glu-1", mediator);

        mediator.registerDevice(heart);
        mediator.registerDevice(glu);

        int runtime = Integer.parseInt(System.getenv().getOrDefault("RUNTIME_SECONDS", "10"));
        ScheduledExecutorService svc = Executors.newScheduledThreadPool(1);

        Runnable simulate = new Runnable() {
            private int i = 0;
            @Override
            public void run() {
                try {
                    double heartRate = 60 + Math.random()*100; // 60-160
                    double glucose = 60 + Math.random()*160; // 60-220
                    heart.sendReading(heartRate);
                    glu.sendReading(glucose);
                    i++;
                    if (i >= runtime) {
                        svc.shutdown();
                    }
                } catch (Exception e) {
                    logger.severe("Simulation error: " + e.getMessage());
                }
            }
        };

        svc.scheduleAtFixedRate(simulate, 0, 1, TimeUnit.SECONDS);
        try { svc.awaitTermination(runtime+5, TimeUnit.SECONDS); } catch (InterruptedException ignored) {}
        logger.info("Mediator demo finished.");
    }
}
