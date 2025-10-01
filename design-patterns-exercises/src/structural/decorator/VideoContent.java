package structural.decorator;

public class VideoContent extends ModuleDecorator {
    public VideoContent(CourseModule inner){ super(inner); }
    @Override
    public String render(){ return inner.render() + " + Video"; }
}
