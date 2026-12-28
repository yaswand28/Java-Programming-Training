import java.util.Scanner;
public class throwmethod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        if(age < 18){
            throw new IllegalArgumentException("Not eligible to vote");
        }
        System.out.println("Eligible to vote");
        sc.close();
    }
}
