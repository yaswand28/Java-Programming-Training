public class methodoverloading {
    static int multiply(int a,int b){
        return a * b;
    }
    static int multiply(int a,int b,int c){
        return a * b * c;
    }
    static double multiply(double a,double b){
        return a * b;
    }
    public static void main(String[] args){
        System.out.println(multiply(8, 28));
        System.out.println(multiply(19, 17, 9));
        System.out.println(multiply(8.6, 28.03));
    }
}
