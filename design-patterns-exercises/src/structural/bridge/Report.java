package structural.bridge;

public class Report extends Document {
    public Report(Format f){ super(f); }
    @Override
    public String generate(String title, String body) {
        return format.format(title + " [Report]", body);
    }
}
