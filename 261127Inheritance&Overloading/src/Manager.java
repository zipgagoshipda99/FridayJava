public class Manager extends Employee {
    int teamSize;

    Manager(String name, int teamSize) {
        super(name, 400);
        this.teamSize = teamSize;
    }

    void meeting(){
        System.out.println(name + "의 팀원 : "+teamSize+" 명");
    }
}
