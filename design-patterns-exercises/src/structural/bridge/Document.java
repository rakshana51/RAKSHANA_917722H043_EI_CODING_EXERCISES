package structural.bridge;

public abstract class Document {
    protected Format format;
    public Document(Format f){ this.format = f; }
    public void setFormat(Format format) {
        this.format = format;
    }

    public abstract String generate(String title, String body);
}
