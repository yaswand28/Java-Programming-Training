class vehicles{
    void horn(){
        System.out.println("vehicle sound system");
    }
}
class car extends vehicles{
    @Override
    void horn(){
        System.out.println("Car Horn System");
    }
}
class bike extends vehicles{
    @Override
    void horn(){
        System.out.println("Bike Horn System");
    }
}
class bus extends vehicles{
    @Override
    void horn(){
        System.out.println("Bus Horn System");
    }
}
public class morpractice1{
    public static void main(String[] args) {
        car c = new car();
        c.horn();
    }
}