package structural.decorator;

public class Assignment extends ModuleDecorator {
    public Assignment(CourseModule inner){ super(inner); }
    @Override
    public String render(){ return inner.render() + " + Assignment"; }
}
