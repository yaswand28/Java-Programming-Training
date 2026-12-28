import java.util.Scanner;
public class throwpractice3 {
    static void divide(int num1, int num2) throws Exception{
        if(num2==0){
            throw new Exception();
        }
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter num one: ");
        int num1=sc.nextInt();
        System.out.println("Enter num two: ");
        int num2=sc.nextInt();
        try{
            divide(num1,num2);
        }
        catch(Exception e){
            System.out.println("Error");
        }
        sc.close();
    }
}

