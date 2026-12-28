import java.util.Scanner;
public class exceptionhandlingpractice1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Salary :" );
        int a = sc.nextInt();
        System.out.print("Enter bonus :");
        int b = sc.nextInt();
       
        try{
            System.out.println("Order process started");
            try{
                int finalsalary = a + b;
                System.out.println("Final Salary: " + finalsalary);
            }
            catch(IllegalArgumentException e){
                System.out.println("Invalid Input");
            }
            System.out.println("Employee salary checked");
        }catch(Exception e){
            System.out.println("unable to calculate salary");
        }
        System.out.println("Final Salary Calculated");
        sc.close();
    }
}

