package Review261127Inheritance_Overloading;

public class Goblin extends Monster {
    private int gold;

    Goblin(String name, int gold) {
        super(name, 45, 8, 1);
        this.gold = gold;
    }

    @Override
    public void attack(Monster target, int bonus) {
        super.attack(target, bonus);
        gold += 5;
        System.out.println(getName() + " 골드 5 획득! (보유 " + gold + " )");
    }

    public int getGold() {
        return gold;
    }
}
