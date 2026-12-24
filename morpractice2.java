class Employe{
    void calculateBonus(double salary){
        System.out.println("Employee bonus");
    }
}
class Manager extends Employe{
    @Override
    void calculateBonus(double salary){
        double bonus = salary*15/100;
        System.out.println("salary" + bonus);
        System.out.println("Manager Bonus:" + bonus);
    }
}
public class morpractice2{
    public static void main(String[] args) {
        Manager m = new Manager();
        m.calculateBonus(50000);
    }
}