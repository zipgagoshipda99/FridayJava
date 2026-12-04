package Review261127Inheritance_Overloading.Mission2;

import java.util.Random;

public class MonsterMain {
    public static void main(String[] args) {
        int loopCount = 0;
        Random r = new Random();
        Slime slime = new Slime("슬라임");
        Goblin goblin = new Goblin("고블린", 50);
        Dragon dragon = new Dragon("드래곤", 1);

        while (dragon.isAlive() && (slime.isAlive() || goblin.isAlive())) {
            loopCount++;
            System.out.println("\n == " + loopCount + " 라운드 ==");
            if (slime.isAlive() && dragon.isAlive())
                slime.attack(dragon, 1);
            if (goblin.isAlive() && dragon.isAlive())
                goblin.attack(dragon, 2);

            // #region 드래곤이 누굴 공격할지 판별하는 부분. (둘다 살아있으면 둘 중에 하나 랜덤으로 공격/한명만 살아있으면 그 친구만 공격.)
            if (dragon.isAlive()) {
                Monster target;

                if (slime.isAlive() && goblin.isAlive()) {
                    if (r.nextBoolean())
                        target = slime;
                    else
                        target = goblin;
                }
                // 둘 중의 하나가 살아있는지 판별하는거
                else if (slime.isAlive())
                    target = slime;
                else
                    target = goblin;
                if (loopCount == 3) {
                    dragon.breathFire(target);
                } else
                    dragon.attack(target, 1);

            }
            // #endregion

        }
        if (!dragon.isAlive()) {
            System.out.println("드래곤이 쓰러졌다!");
            System.out.printf("영웅 승리!!! 총 " + "(%d)" + "라운드\n", loopCount);
        } else {
            System.out.println("\n영웅 패배");
        }
        System.out.println("생성된 몬스터 수 : " + Monster.getCount());
        System.out.println("고블린이 가진 골드 : " + goblin.getGold());
        slime.wobble();
    }
}
