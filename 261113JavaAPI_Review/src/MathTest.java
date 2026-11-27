import java.util.Random;

public class MathTest {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Random r = new Random();
        
        //nextInt() : 0~n-1까지의 숫자 중 랜덤
        //주사위 1~6
        int dice = r.nextInt(1,7);
        System.out.println(dice);
    }
}
