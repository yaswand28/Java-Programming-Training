import java.util.*;
class Employee implements Comparable<Employee>{
    int id;
    String name;
    int salary;

    Employee(int id,String name,int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int compareTo(Employee e){
        return this.salary - e.salary;
    }
}
public class compareableemployee{
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Abbay", 25000));
        employees.add(new Employee(102, "Surya Sottamuthu", 60000));
        employees.add(new Employee(103, "Saatayadi Sanjay", 50000));
        employees.add(new Employee(104, "Sunandhagopi", 40000));
        Collections.sort(employees);
        System.out.println("Employees sorted by salary");
        for(Employee e : employees){
            System.out.println(e.id + " "+e.name+" "+e.salary);
        }
    }
}
