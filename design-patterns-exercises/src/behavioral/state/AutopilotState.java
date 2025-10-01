package behavioral.state;

import java.util.logging.Logger;

public class AutopilotState implements CarState {
    private static final Logger logger = Logger.getLogger(AutopilotState.class.getName());
    @Override
    public void handleSteering(double angle) {
        // autopilot may ignore aggressive steering
        if (Math.abs(angle) > 30) {
            logger.warning(() -> "Autopilot ignoring extreme steering: " + angle);
        } else {
            logger.info(() -> "Autopilot steering executed: " + angle);
        }
    }
    @Override
    public void handleBrake(double pressure) {
        logger.info(() -> "Autopilot brake modulated: " + pressure*0.8);
    }
    @Override
    public String name() { return "Autopilot"; }
}
