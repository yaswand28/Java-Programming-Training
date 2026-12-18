public class employeeclass {
    String name;
    int salary;
    String company;
    void displayName(){
        System.out.println("Employee Name: " + name);
    }
    void displaysalary(){
        System.out.println("Salary: " + salary);
    }
    void displaycompany(){
        System.out.println("Company :" + company);
    }
            public static void main(String[] args) {
                employeeclass s1 = new employeeclass();
                s1.name = "Doomsday Surya";
                s1.displayName();
                s1.salary = 64000;
                s1.displaysalary();
                s1.company = "Infosys";
                s1.displaycompany();
        }
}
