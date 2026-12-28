import java.util.Scanner;
public class throwpractice1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the password :" );
        String a = sc.nextLine();
        if(a.length() < 8){
            throw new IllegalArgumentException("Password must contain at least 8 characters");
        }
        System.out.println("Password accepted");
        sc.close();
    }
} 

