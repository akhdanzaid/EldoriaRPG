package character;

public abstract class Character {
    protected String name;
    protected int hp;
    protected int attack;
    protected int defense;

    public Character(String name, int hp, int attack, int defense) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void receiveDamage(int damage) {
        int actualDamage = Math.max(0, damage - defense);
        hp -= actualDamage;
        System.out.println(name + " menerima " + actualDamage + " damage.");
    }

    public String getHpBar() {
        int bar = Math.max(hp / 2, 0);
        return "[" + "#".repeat(bar) + " ".repeat(50 - bar) + "] " + hp + " HP";
    }

    public abstract void attack(Character target);
}
