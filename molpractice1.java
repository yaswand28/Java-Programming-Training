class METHOD{
    int total(int a,int b){
        return a + b;
    }int total(int a,int b,int c){
        return a+b+c;
    }double avg(int a,int b){
        return ((a+b)/2.0);
    }double avg(int a,int b,int c){
        return ((a+b)/3.0);
    }
}
public class molpractice1{
    public static void main(String[] args) {
        METHOD m = new METHOD();
        System.out.println(m.total(10,20));
        System.out.println(m.total(10, 20, 30));
        System.out.println(m.avg(10, 20));
        System.out.println(m.avg(10, 20, 30));
    }
}
