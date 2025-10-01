package creational.prototype;

public interface GameCharacter extends Cloneable {
    GameCharacter cloneCharacter();
    String info();
}
