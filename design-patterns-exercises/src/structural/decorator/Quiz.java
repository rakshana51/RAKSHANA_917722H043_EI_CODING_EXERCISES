package structural.decorator;

public class Quiz extends ModuleDecorator {
    public Quiz(CourseModule inner){ super(inner); }
    @Override
    public String render(){ return inner.render() + " + Quiz"; }
}
