public class methodoverloading1{
    int add(int a,int b){
        return a + b;
    }
    int add(int a,int b,int c){
        return a + b + c;
    }
    double add(double a,double b){
        return a + b;
    }
    double add(int a,double b){
        return a + b;
    }
    double add(double b,int a){
        return b + a;
    }
    public static void main(String[] args) {
        methodoverloading1 m = new methodoverloading1();
        System.out.println(m.add(2,8));
        System.out.println(m.add(2,8,15));
        System.out.println(m.add(3.2,9.2));
        System.out.println(m.add(4,8.2));
        System.out.println(m.add(9.2,4));
    }
}