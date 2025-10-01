package behavioral.state;

public interface CarState {
    void handleSteering(double angle);
    void handleBrake(double pressure);
    String name();
}
