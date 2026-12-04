package Review261127Inheritance_Overloading.Mission2;

public class Slime extends Monster {
    Slime(String name) {
        super(name, 40, 6, 0);

    }

    public void wobble() {
        System.out.println(getName() + ": 꿈툴꿈툴");
    }
}
