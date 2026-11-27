public class StringTest {
    public static void main(String[] args) {
        String saved = "java1234";
        String input = new String("java1234");
        ;
        // if(saved == input)
        // 값 뿐만 아니라 메모리상 위치도 똑같은지(객체가 같은지도 ㄱㄴ)
        // 체크를 해서 아무리 값이 같아도 로그인 실패가 뜸.
        if (saved.equals(input)) {
            System.out.println("로그인 성공");
        } else {
            System.out.println("로그인 실패");
        }
    }
}
