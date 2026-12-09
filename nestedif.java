import java.util.Scanner;
public class nestedif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your marks:");
        int mark = sc.nextInt();

        if (mark >= 35){
            System.out.println("Pass");

            if (mark >= 75){
                System.out.println("Distinction");               
            } else {
                System.out.println("not a distinction");
            }
        } else {
            System.out.println("fail");
        }
        sc.close();

    }
}
        