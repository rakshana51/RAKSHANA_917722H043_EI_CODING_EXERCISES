package structural.bridge;

public class HTMLFormat implements Format {
    @Override
    public String format(String title, String body) {
        return "<html><head><title>"+title+"</title></head><body><h1>"+title+"</h1><p>"+body+"</p></body></html>";
    }
    @Override
    public String name(){return "HTML"; }
}
