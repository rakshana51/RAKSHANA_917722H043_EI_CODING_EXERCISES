package creational.factory;

public class BERTModel implements AIModel {
    @Override
    public String predict(String input) {
        return "BERT features for: " + input;
    }
    @Override
    public String modelName() { return "BERTModel"; }
}
