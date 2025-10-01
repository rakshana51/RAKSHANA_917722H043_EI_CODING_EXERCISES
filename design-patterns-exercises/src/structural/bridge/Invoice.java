package structural.bridge;

public class Invoice extends Document {
    public Invoice(Format f){ super(f); }
    @Override
    public String generate(String title, String body) {
        return format.format(title + " [Invoice]", body);
    }
}
