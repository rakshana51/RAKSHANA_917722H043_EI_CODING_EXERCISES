package behavioral.state;

import java.util.logging.Logger;

public class ManualState implements CarState {
    private static final Logger logger = Logger.getLogger(ManualState.class.getName());
    @Override
    public void handleSteering(double angle) {
        logger.info(() -> "Manual steering applied: " + angle);
    }
    @Override
    public void handleBrake(double pressure) {
        logger.info(() -> "Manual brake applied: " + pressure);
    }
    @Override
    public String name() { return "Manual"; }
}
