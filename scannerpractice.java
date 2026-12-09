import java.util.Scanner;
public class scannerpractice {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your favourite food:");
        String food = sc.nextLine();

        System.out.println("Enter your favourite location:");
        String location = sc.nextLine();

        System.out.println("Enter your fav time:");
        String time = sc.nextLine();

        System.out.println(food);
        System.out.println(location);
        System.out.println(time);

        sc.close();
    }
    
}
