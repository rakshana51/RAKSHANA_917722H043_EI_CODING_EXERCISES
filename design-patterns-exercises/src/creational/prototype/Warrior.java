package creational.prototype;

public class Warrior implements GameCharacter {
    private String name;
    private int hp;
    private int attack;

    public Warrior(String name, int hp, int attack) {
        this.name = name; this.hp = hp; this.attack = attack;
    }

    @Override
    public GameCharacter cloneCharacter() {
        return new Warrior(name, hp, attack);
    }

    @Override
    public String info() {
        return String.format("Warrior{name=%s,hp=%d,atk=%d}", name,hp,attack);
    }

    public void customize(String newName, int hpAdd) {
        this.name = newName;
        this.hp += hpAdd;
    }
}
