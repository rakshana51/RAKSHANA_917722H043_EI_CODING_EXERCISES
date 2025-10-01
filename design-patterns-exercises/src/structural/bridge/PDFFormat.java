package structural.bridge;

public class PDFFormat implements Format {
    @Override
    public String format(String title, String body) {
        return "[PDF]\nTitle: " + title + "\n" + body;
    }
    @Override
    public String name(){return "PDF"; }
}
