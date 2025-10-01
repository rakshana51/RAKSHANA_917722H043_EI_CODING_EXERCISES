package behavioral.mediator;

import java.util.*;
import java.util.logging.Logger;

/**
 * Decides when to alert doctors or trigger emergency services.
 */
public class HealthcareMediator implements Mediator {
    private final Map<String, MedicalDevice> devices = new HashMap<>();
    private static final Logger logger = Logger.getLogger(HealthcareMediator.class.getName());

    @Override
    public void registerDevice(MedicalDevice d) {
        devices.put(d.getId(), d);
        logger.info(() -> "Registered device " + d.getId());
    }

    @Override
    public void receive(MedicalDevice from, String type, double value) {
        try {
            // simple rules: heart > 140 -> emergency; glucose < 70 -> alert
            if ("HEART".equals(type)) {
                if (value > 140) {
                    triggerEmergency(from, "High heart rate: " + value);
                } else if (value > 100) {
                    notifyDoctor(from, "Elevated heart rate: " + value);
                }
            } else if ("GLUCOSE".equals(type)) {
                if (value < 70) {
                    triggerEmergency(from, "Low glucose: " + value);
                } else if (value > 180) {
                    notifyDoctor(from, "High glucose: " + value);
                }
            }
        } catch (Exception e) {
            logger.severe("Error processing reading: " + e.getMessage());
        }
    }

    private void notifyDoctor(MedicalDevice d, String msg) {
        logger.warning(() -> "Notify doctor for " + d.getId() + " : " + msg);
    }

    private void triggerEmergency(MedicalDevice d, String msg) {
        logger.severe(() -> "TRIGGER EMERGENCY for " + d.getId() + " : " + msg);
    }
}
