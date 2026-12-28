import java.util.Scanner;
public class throwpractice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the quantity : " );
        int a = sc.nextInt();
        if(a <= 0){
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        int b = 100;
        double finalprice = a * b;
        System.out.println("Final Price: " + finalprice);
        sc.close();
    }
} 
