package creational.factory;

public class ModelFactory {
    public static AIModel create(String type) {
        if (type == null) throw new IllegalArgumentException("type required");
        switch (type.toUpperCase()) {
            case "GPT": return new GPTModel();
            case "BERT": return new BERTModel();
            case "VISION": return new VisionModel();
            default: throw new UnsupportedOperationException("Unknown model type: " + type);
        }
    }
}
