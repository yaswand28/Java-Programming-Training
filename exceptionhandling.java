public class exceptionhandling {
    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 5;
            int c = a / b;
            System.out.println(c);
        }
        catch(ArithmeticException e){
            System.out.println("Invalid input");
        }
    }
}
