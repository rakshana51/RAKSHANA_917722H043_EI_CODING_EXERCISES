package behavioral.mediator;

import java.util.logging.Logger;

public class GlucoseSensor implements MedicalDevice {
    private final String id;
    private final Mediator mediator;
    private static final Logger logger = Logger.getLogger(GlucoseSensor.class.getName());

    public GlucoseSensor(String id, Mediator mediator) {
        this.id = id;
        this.mediator = mediator;
    }

    @Override
    public void sendReading(double value) {
        logger.info(() -> id + " sending glucose: " + value);
        mediator.receive(this, "GLUCOSE", value);
    }

    @Override
    public String getId() { return id; }
}
