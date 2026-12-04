package Review261127Inheritance_Overloading.Mission1;

import java.util.Random;

public class Monster {

    private String name;
    private int hp;
    private int maxHp;
    private int attackPower;
    private int defense;
    private static int count = 0;

    Monster(String name, int hp, int attackPower, int defense) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        count++;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHP() {
        return maxHp;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getDefense() {
        return defense;
    }

    public static int getCount() {
        return count;
    }

    public void PrintMonsterInfo() {
        System.out.printf("%s : %d hp, %d attackPower, %d defense", name, hp, attackPower, defense);
        System.out.println();
    }

    public void attack(Monster target, int bonus) {
        int damage = calcDamage(target) + bonus;
        target.takeDamage(damage);
        System.out.println(this.name + " -> " + target.name + ": " + this.calcDamage(target));
    }

    public void takeDamage(int dmg) {
        this.hp -= dmg;
        fixHp();
    }

    public int calcDamage(Monster target) {
        Random r = new Random();
        int damage = attackPower + r.nextInt(3);
        if (r.nextInt(100) < 20) { // 0~99
            damage = (int) Math.round(damage * 1.5);
        }
        return Math.max(1, damage - target.defense);
    }

    public boolean isAlive() {
        return hp > 0;
    }

    private void fixHp() { // hp 관련 보호막 메소드
        if (hp < 0) {
            hp = 0;
        }
        if (hp > maxHp)
            hp = maxHp;
    }

    public void heal(int amount) {
        hp += amount;
        fixHp();
    }
}
