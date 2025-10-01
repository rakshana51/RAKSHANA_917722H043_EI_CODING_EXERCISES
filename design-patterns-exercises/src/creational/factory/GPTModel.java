package creational.factory;

public class GPTModel implements AIModel {
    @Override
    public String predict(String input) {
        return "GPT predicted: " + input.toUpperCase();
    }
    @Override
    public String modelName() { return "GPTModel"; }
}
