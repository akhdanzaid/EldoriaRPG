// Enemy.java
package character;

public class Enemy {
    private String name;
    private int hp;
    private int attack;

    public Enemy(String name, int hp, int attack) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
    }

    public String getName() {
        return name;
    }

    public String getHpBar() {
        int bar = Math.max(0, Math.min(50, hp / 2));
        return "[" + "#".repeat(bar) + " ".repeat(50 - bar) + "] " + hp + " HP";
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) hp = 0;
    }

    public void attack(Player player) {
        System.out.println(name + " menyerang!");
        player.takeDamage(attack);
    }
}