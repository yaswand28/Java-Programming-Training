public class exceptionhandling1 {
    public static void main(String[] args) {
        int[] numbers = {10,20,30};
        try{
            int result = 10 / 0;
            System.out.println(numbers[5]);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Array index");
        }
        System.out.println("Program Completed");
    }
}
