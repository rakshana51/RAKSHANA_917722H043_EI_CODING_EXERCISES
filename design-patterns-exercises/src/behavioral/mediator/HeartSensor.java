package behavioral.mediator;

import java.util.logging.Logger;

public class HeartSensor implements MedicalDevice {
    private final String id;
    private final Mediator mediator;
    private static final Logger logger = Logger.getLogger(HeartSensor.class.getName());

    public HeartSensor(String id, Mediator mediator) {
        this.id = id;
        this.mediator = mediator;
    }

    @Override
    public void sendReading(double value) {
        logger.info(() -> id + " sending heart rate: " + value);
        mediator.receive(this, "HEART", value);
    }

    @Override
    public String getId() { return id; }
}
