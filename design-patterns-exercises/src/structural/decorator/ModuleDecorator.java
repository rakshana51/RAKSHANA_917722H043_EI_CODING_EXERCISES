package structural.decorator;

public abstract class ModuleDecorator implements CourseModule {
    protected final CourseModule inner;
    public ModuleDecorator(CourseModule inner){ this.inner = inner; }
    public abstract String render();
}
