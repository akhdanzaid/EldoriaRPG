package item;

public abstract class Equipment {
    protected String name;
    protected int bonus;

    public Equipment(String name, int bonus) {
        this.name = name;
        this.bonus = bonus;
    }

    public String getName() {
        return name;
    }

    public int getBonus() {
        return bonus;
    }

    public abstract String getType();
}