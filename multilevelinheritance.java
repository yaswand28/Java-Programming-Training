class STUdent{
    String name = "Surya Sottamuthu";
    int age = 69;
    double salary = 69696;
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);
    }
}
class STUdent2 extends STUdent{

}
class STUdent3 extends STUdent2{

}
public class multilevelinheritance{
    public static void main(String[] args) {
        STUdent2 s1 = new STUdent2();
        STUdent3 s2 = new STUdent3();
        s1.display();
        s2.display();
    }
}
