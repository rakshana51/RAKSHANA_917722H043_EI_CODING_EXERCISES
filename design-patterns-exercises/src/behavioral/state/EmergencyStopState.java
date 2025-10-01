package behavioral.state;

import java.util.logging.Logger;

public class EmergencyStopState implements CarState {
    private static final Logger logger = Logger.getLogger(EmergencyStopState.class.getName());
    @Override
    public void handleSteering(double angle) {
        logger.warning("Emergency: steering locked");
    }
    @Override
    public void handleBrake(double pressure) {
        logger.severe("Emergency: brakes full applied");
    }
    @Override
    public String name() { return "EmergencyStop"; }
}
