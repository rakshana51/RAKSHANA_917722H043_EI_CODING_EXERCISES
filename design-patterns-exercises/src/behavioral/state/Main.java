package behavioral.state;

import java.util.logging.*;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        Logger root = Logger.getLogger("");
        root.setLevel(Level.INFO);

        Car car = new Car(new ManualState());
        int runtime = Integer.parseInt(System.getenv().getOrDefault("RUNTIME_SECONDS", "8"));
        ScheduledExecutorService svc = Executors.newScheduledThreadPool(1);

        svc.scheduleAtFixedRate(new Runnable() {
            private int t=0;
            @Override
            public void run() {
                try {
                    if (t==2) car.setState(new AutopilotState());
                    if (t==5) car.setState(new EmergencyStopState());
                    double steer = (Math.random()-0.5)*80; // -40..40
                    double brake = Math.random();
                    car.steering(steer);
                    car.brake(brake);
                    t++;
                    if (t>=runtime) svc.shutdown();
                } catch (Exception e) { Logger.getLogger(Main.class.getName()).severe(e.getMessage()); }
            }
        },0,1,TimeUnit.SECONDS);

        try { svc.awaitTermination(runtime+5, TimeUnit.SECONDS);} catch (InterruptedException ignored){}
        Logger.getLogger(Main.class.getName()).info("State pattern demo finished.");
    }
}
