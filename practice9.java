import java.util.Scanner;
public class practice9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         System.out.print("Enter year:");
         int number = sc.nextInt();
        if(number%4==0){
            System.out.println("it is Leap year");
        }else{
            System.out.println("it is not Leap year");
        }
        sc.close();
    }
}