package creational.factory;

public class VisionModel implements AIModel {
    @Override
    public String predict(String input) {
        return "Vision detected objects in: " + input;
    }
    @Override
    public String modelName() { return "VisionModel"; }
}
