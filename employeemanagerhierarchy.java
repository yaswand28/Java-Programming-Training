
import java.util.Scanner;
class Emmployee {
    String name;
    int employeeId;
    double salary;
    Emmployee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }
}
class Manager extends Emmployee {
    double bonus;
    Manager(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }
    double calculateTotalSalary() {
        return salary + bonus;
    }
    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + (int) salary);
        System.out.println("Bonus: " + (int) bonus);
        System.out.println("Total Salary: " + (int) calculateTotalSalary());
    }
}
public class employeemanagerhierarchy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int employeeId = sc.nextInt();
        double salary = sc.nextDouble();
        double bonus = sc.nextDouble();
        Manager manager = new Manager(name, employeeId, salary, bonus);
        manager.displayDetails();
        sc.close();
    }
}
