import java.util.Scanner;
public class practice10{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter purchase amount:");
        double purchase = sc.nextInt();
        System.out.print("Enter membership type(Premium/Regular):");
        String membership = sc.nextLine();
        if (purchase >= 5000){
           if (membership == "Premium"){
                System.out.println("You get 20% discount"+ purchase/100*20);
            } else {
                System.out.println("You get 10% discount"+ purchase/100*10);
            } 
        } else if (purchase >= 2000){
            System.out.println("You get 5% discount"+ purchase/100*5);
        } else {
            System.out.println("No Discount");
        }
        sc.close();
    }
}



