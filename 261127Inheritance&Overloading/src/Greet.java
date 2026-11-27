public class Greet {
    //메소드 오버로딩:
    //메소드의 이름은 같고, 매개변수의 개수 또는 자료형이 같은
    void hello() {
        System.out.println("Hello old friend.");
    }

    void hello(String name){
        System.out.println("Hello " +name+ ", its been a loooong time.");
    }
    void hello(String greetWord, String name){
        System.out.println(greetWord + "! " + name + ".");
    }
}
