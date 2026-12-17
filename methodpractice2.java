public class methodpractice2 {
    static int addition (int a,int b){
        return a + b;
    }
    static int subtract (int a,int b){
        return a - b;
    }
    static int multiply(int a,int b){
        return a * b;
    }
    static int divide(int a,int b){
        return a/b;
    }
    public static void main(String[] args) {
        System.out.println("Addition: " + addition(8, 6));
        System.out.println("Subtract: " + subtract(60, 40));
        System.out.println("Multiplication: " + multiply(8, 6));
        System.out.println("Division: " + divide(100, 10));
    }
}