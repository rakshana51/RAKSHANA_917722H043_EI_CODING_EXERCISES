package structural.decorator;

public class BaseModule implements CourseModule {
    private final String title;
    public BaseModule(String title){ this.title = title; }
    @Override
    public String render(){ return "Module: " + title; }
}
