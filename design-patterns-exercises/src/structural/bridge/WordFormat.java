package structural.bridge;

public class WordFormat implements Format {
    @Override
    public String format(String title, String body) {
        return "[Word]\nTitle: " + title + "\n" + body;
    }

    @Override
    public String name() {
        return "Word";
    }
}
