abstract class animall {
    abstract void sound();
}
class Dogs extends animall{
    @Override
    void sound(){
        System.out.println("Dog Barks");
    }
}
class Cats extends animall {
    @Override
    void sound(){
        System.out.println("Cat Meows");
    }
}
public class abstraction {
    public static void main(String[] args) {
        Dogs d = new Dogs();
        Cats c = new Cats();
        d.sound();
        c.sound();
    }
}
