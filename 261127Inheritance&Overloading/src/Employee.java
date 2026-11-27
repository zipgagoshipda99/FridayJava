public class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
    
    void work() {
        System.out.println(name + ": 월급 " + salary + "만원");
    }
}
