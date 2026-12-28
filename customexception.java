import java.util.Scanner;
class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String message){
        super(message);
    }
}
public class customexception {
    static void checkBalance(int balance) throws InsufficientBalanceException{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Balance :" );
        int a = sc.nextInt();
        System.out.print("Enter Withdrawal Amount :");
        int b = sc.nextInt();
        if(b > a || b <= 0){
            throw new IllegalArgumentException("Invalid Amount");
        }
        int balancee = a - b;
        System.out.println("Remaining Balance :" + balancee);
        sc.close();
        }
    }

      