package Mission1;

import java.util.Random;

public class MonsterMain {
    public static void main(String[] args) {
        int loopCount = 0;
        Random r = new Random();
        Monster slime = new Monster(
            "슬라임", 90 + r.nextInt(21), 5 + r.nextInt(6), r.nextInt(3));
        Monster goblin = new Monster(
            "고블린", 80 + r.nextInt(21), 5 + r.nextInt(10), r.nextInt(3));
        Monster boss = new Monster(
            "드래곤", 100, 10, 2);
        // boss.PrintMonsterInfo();
        // slime.attack(boss);
        // boss.PrintMonsterInfo();
        // System.out.println("count : " + Monster.getCount());
        
        while(slime.isAlive() && goblin.isAlive() && boss.isAlive()){
            loopCount++;
            System.out.printf("===== %d 라운드 ======\n", loopCount);
            slime.attack(boss);
            //boss.PrintMonsterInfo();
            goblin.attack(boss);
            //boss.PrintMonsterInfo();
            if(r.nextBoolean()){
                boss.attack(slime);
                //slime.PrintMonsterInfo();
            }
            else{
                boss.attack(goblin);
                //goblin.PrintMonsterInfo();
            }
            if(!boss.isAlive()){
                System.out.println("드래곤이 쓰러졌다!");
                System.out.printf("영웅 승리 총 " + "(%d)" + "라운드", loopCount);
            }
            if((boss.isAlive() && !slime.isAlive()) || (boss.isAlive() && !goblin.isAlive())){
                if(!slime.isAlive()){
                    System.out.println("슬라임이 죽음");
                }
                else 
                    System.out.println("고블린이 죽음");
                System.out.println("영웅 패배");
            }
        }
    }
}
