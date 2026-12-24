abstract class VEHICLE{
    String brand;
    void start(){
        System.out.println("Vehicle Started");
    }
    abstract void fuelType();
}
class CAR extends VEHICLE{
    void fuelType(){
        System.out.println("Petrol");
    }
}
class BIKE extends VEHICLE{
    void fuelType(){
        System.out.println("Petrol");
    }
}
public class abstractclass {
    public static void main(String[] args) {
        CAR c = new CAR();
        BIKE b = new BIKE();
        c.fuelType();
        b.fuelType();
    }
}
