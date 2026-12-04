package Review261127Inheritance_Overloading.Mission2;

public class Goblin extends Monster {
    private int gold;

    Goblin(String name, int gold) {
        super(name, 45, 8, 1);
        this.gold = gold;
    }

    public int getGold() {
        return gold;
    }
}
