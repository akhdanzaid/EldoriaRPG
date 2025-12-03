package item;

public class Armor extends Equipment {
    public Armor(String name, int bonus) {
        super(name, bonus);
    }

    @Override
    public String getType() {
        return "Armor";
    }
}