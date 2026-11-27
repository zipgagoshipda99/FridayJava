package Mission1;

import java.util.Random;

public class Monster {

    private static int count = 0;

    private String name;
    private int hp;
    private int attackPower;
    private int defense;

    Monster(String name, int hp, int attackPower, int defense) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public void PrintMonsterInfo() {
        System.out.printf("%s : %d hp, %d attackPower, %d defense", name, hp, attackPower, defense);
        System.out.println();
    }

    public void attack(Monster target) {
        target.takeDamage(this.calcDamage(target));
        System.out.println(this.name + " -> " + target.name + ": " + this.calcDamage(target));
    }

    public void takeDamage(int dmg) {
        this.hp -= dmg;
        fixHp();
    }

    public int calcDamage(Monster target) {
        Random r = new Random();
        int damage = attackPower + r.nextInt(3);
        if (r.nextInt(101) < 20) {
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
    }
}
