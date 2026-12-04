package Review261127Inheritance_Overloading.Mission2;

public class Dragon extends Monster {
    private int fireLevel;

    Dragon(String name, int fireLevel) {
        super(name, 100, 9, 2);
        this.fireLevel = fireLevel;
    }

    public void breathFire(Monster target) {
        System.out.println(getName() + " -> " + target.getName() + ": " + this.calcDamage(target));
        System.out.println("드래곤이 불을 내뿜어 보너스 + " + (fireLevel * 3) + " dmg를 " + target.getName() + "(이) 받음.");
        target.attack(target, fireLevel * 3);
    }
}
