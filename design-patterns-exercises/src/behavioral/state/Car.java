package behavioral.state;

import java.util.logging.Logger;

public class Car {
    private CarState state;
    private static final Logger logger = Logger.getLogger(Car.class.getName());

    public Car(CarState initial) {
        this.state = initial;
    }

    public void setState(CarState s) {
        logger.info(() -> "State changed: " + s.name());
        this.state = s;
    }

    public void steering(double angle) {
        state.handleSteering(angle);
    }

    public void brake(double pressure) {
        state.handleBrake(pressure);
    }
}
