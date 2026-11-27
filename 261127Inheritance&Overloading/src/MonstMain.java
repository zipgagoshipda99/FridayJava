import java.util.Random;

public class MonstMain {
    public static void main(String[] args) {
        int loopCount = 0;
        Random r = new Random();
        Monster enderman = new Monster("Enderman", 67 + r.nextInt(21), 5 + r.nextInt(6), r.nextInt(3));
        Monster coolguy = new Monster("CoolGuy", 10 + r.nextInt(11), 1 + r.nextInt(5), r.nextInt(3));

        Monster dragon = new Monster("Dragon", 50, 15, 2);
        
        while (dragon.isAlive() && (enderman.isAlive() || coolguy.isAlive())) {
            loopCount++;
            System.out.println("\n == " + loopCount + " 라운드 ==");
            if (enderman.isAlive() && dragon.isAlive())
                enderman.attack(dragon);
            if (coolguy.isAlive() && dragon.isAlive())
                coolguy.attack(dragon);


            //#region 드래곤 누굴 공격할지 판별하는 부분. (둘다 살아있으면 둘 중에 하나 랜덤으로 공격/한명만 살아있으면 그 친구만 공격.) 
            if (dragon.isAlive()) {
                Monster target;
                if (enderman.isAlive() && coolguy.isAlive()) {
                    if (r.nextBoolean())
                        target = enderman;
                    else
                        target = coolguy;
                }
                //둘 중의 하나가 살아있는지 판별하는거 
                else if(enderman.isAlive()) 
                    target = enderman;
                else 
                    target = coolguy;
                dragon.attack(target);
            }
            //#endregion

        }
        if(!dragon.isAlive()){
            System.out.println("드래곤이 쓰러졌다!");
            System.out.printf("영웅 승리!!! 총 " + "(%d)" + "라운드\n" , loopCount);
        }
        else{
            System.out.println("\n영웅 패배");
        }
        System.out.println("생성된 몬스터 수 : " + Monster.getCount());
    
    }
}
