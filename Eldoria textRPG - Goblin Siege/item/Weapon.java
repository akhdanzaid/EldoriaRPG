package item;

public class Weapon extends Equipment {
    public Weapon(String name, int bonus) {
        super(name, bonus);
    }

    @Override
    public String getType() {
        return "Weapon";
    }
}