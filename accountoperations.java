import java.util.Scanner;
public class accountoperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Balance :" );
        int a = sc.nextInt();
        System.out.print("Enter Withdrawal Amount :");
        int b = sc.nextInt();
        if(b > a || b <= 0){
            throw new IllegalArgumentException("Invalid Amount");
        }
        int balance = a - b;
        System.out.println("Remaining Balance :" + balance);
        sc.close();
    }
}      