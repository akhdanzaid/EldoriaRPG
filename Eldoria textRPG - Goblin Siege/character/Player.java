// Player.java
package character;

import item.Weapon;
import item.Armor;

public class Player {
    private String name;
    private int maxHp = 100;
    private int hp = 100;
    private int xp = 0;
    private int level = 1;
    private int gold = 50;
    private int potionCount = 1;

    private Armor armor = new Armor("Baju Tipis", 0);
    private Weapon weapon = new Weapon("Tangan Kosong", 0);

    public Player(String name) {
        this.name = name;
    }

    public String getHpBar() {
        int bar = Math.max(0, Math.min(50, hp / 2));
        return "[" + "#".repeat(bar) + " ".repeat(50 - bar) + "] " + hp + " HP";
    }

    public String getName() {
        return name;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public void showStatus() {
        System.out.println("\n== STATUS ==");
        System.out.println("Nama: " + name);
        System.out.println("HP: " + hp + "/" + maxHp);
        System.out.println("Level: " + level + "  XP: " + xp);
        System.out.println("Gold: " + gold);
        System.out.println("Potion: " + potionCount);
        System.out.println("Senjata: " + weapon.getName() + " (" + weapon.getBonus() + ")");
        System.out.println("Armor: " + armor.getName() + " (" + armor.getBonus() + ")");
    }

    public void attack(Enemy enemy) {
        int damage = 10 + weapon.getBonus();
        System.out.println(">> Kamu menyerang dan memberi " + damage + " damage!");
        enemy.takeDamage(damage);
    }

    public void takeDamage(int damage) {
        int reduced = Math.max(0, damage - armor.getBonus());
        hp -= reduced;
        System.out.println(">> Kamu menerima " + damage + " damage!");
    }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
        System.out.println(">> HP kamu pulih menjadi: " + hp);
    }

    public void usePotion() {
        if (potionCount > 0) {
            System.out.println(">> Kamu menggunakan potion!");
            heal(30);
            potionCount--;
        } else {
            System.out.println(">> Kamu tidak punya potion!");
        }
    }

    public void addPotion() {
        potionCount++;
    }

    public int getGold() {
        return gold;
    }

    public int getLevel() {
        return level;
    }

    public boolean spendGold(int amount) {
        if (gold >= amount) {
            gold -= amount;
            return true;
        }
        return false;
    }

    public void addGold(int amount) {
        gold += amount;
    }

    public void gainXP(int amount) {
        xp += amount;
        if (xp >= level * 50) {
            level++;
            maxHp += 20;
            hp = maxHp;
            System.out.println(">> Level naik! Sekarang level: " + level);
        }
    }

    public void equipWeapon(Weapon newWeapon) {
        if (newWeapon.getBonus() > this.weapon.getBonus()) {
            System.out.println(">> Kamu mengganti senjatamu menjadi " + newWeapon.getName());
            this.weapon = newWeapon;
        } else {
            System.out.println(">> Senjatamu sekarang lebih baik!");
        }
    }

    public void equipArmor(Armor newArmor) {
        if (newArmor.getBonus() > this.armor.getBonus()) {
            System.out.println(">> Kamu mengganti armormu menjadi " + newArmor.getName());
            this.armor = newArmor;
        } else {
            System.out.println(">> Armormu sekarang lebih baik!");
        }
    }
}