class EMPLOYEE {
    int emp_id = 101;
    String emp_name = "Surya Gopalamuthu";
    int salary = 65000;
    void display(){
        System.out.println(emp_id);
        System.out.println(emp_name);
        System.out.println(salary);
    }
}
class Manager extends EMPLOYEE{

}
class Developer extends EMPLOYEE{

}
public class Inheritance{
    public static void main(String[] args) {
        Manager m = new Manager();
        Developer d = new Developer();
        m.display();
        d.display();
    }
}
