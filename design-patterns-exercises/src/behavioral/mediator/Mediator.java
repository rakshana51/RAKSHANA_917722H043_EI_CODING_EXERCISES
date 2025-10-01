package behavioral.mediator;

public interface Mediator {
    void registerDevice(MedicalDevice d);
    void receive(MedicalDevice from, String type, double value);
}
