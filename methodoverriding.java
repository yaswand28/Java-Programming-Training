class Parent{
    void display(){
        System.out.println("Parent method");
    }
}
class Child extends Parent{
    @Override
    void display(){
        super.display();
        System.out.println("Child method");
    }
}
public class methodoverriding{
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}