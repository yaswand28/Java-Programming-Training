public class Staticinstance {
    int salary;
    static void displayCompany(){
        System.out.println("Accenture,Infosys,EY");
    }
    void displaysalary(){
        System.out.println("Employee salary: " + salary);
    }
        public static void main(String[] args) {
            Staticinstance.displayCompany(); 
            Staticinstance s1 = new Staticinstance();
            s1.salary = 64000;
            s1.displaysalary();
        }
}
