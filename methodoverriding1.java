class ANIMAL{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class DOG extends ANIMAL{
    @Override
    void sound(){
        super.sound();
        System.out.println("Dog Barks");
    }
}
class Cat extends ANIMAL{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
public class methodoverriding1{
    public static void main(String[] args) {
        DOG c = new DOG();
        c.sound();
    }
}