import java.util.Scanner;
public class practice8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter mark 1:");
        int mark1 = sc.nextInt();

        System.out.println("Enter mark 2:");
        int mark2 = sc.nextInt();

        System.out.println("Enter mark 3:");
        int mark3 = sc.nextInt();

        if (mark1 > mark2){
            if (mark1>mark3){
                System.out.println(mark1+" is the highest mark");               
            }
        }
        if (mark2>mark3){
            if (mark2>mark1){
                System.out.println(mark2+" is the highest mark");   
            }
        } else {
            System.out.println(mark3+"is the highest mark");
        }
        sc.close();
    }
}
        