import java.util.Scanner;
class EMPLOYEEE {
    protected String name;
    protected double baseSalary;
    EMPLOYEEE(String name,double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }
    public double calculateSalary(){
        return baseSalary;
    }
}
class Manager extends EMPLOYEEE{
    Manager(String name,double baseSalary){
        super(name,baseSalary);
    }
    @Override
    public double calculateSalary(){
        return baseSalary * 1.20;
    }
}
class Intern extends EMPLOYEEE{
    Intern(String name,double baseSalary){
        super(name,baseSalary);
    }
    @Override
    public double calculateSalary(){
        return baseSalary * 1.5;
    }
}
public class fieldpractice{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        EMPLOYEEE Employees = new EMPLOYEEE(null, N);
        double total = 0.0;
        for (int i = 0;i < N;i++){
            String type = sc.next();
            String name = sc.next();
        }
        sc.close();
    }
}
