
class Vehicle {
    String brand;
    int speed;
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}
class Car extends Vehicle {
    int numberOfDoors;
    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }
    void displayDetails() {
        System.out.println("Car Details:");
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}
class Bike extends Vehicle {
    String bikeType;
    Bike(String brand, int speed, String bikeType) {
        super(brand, speed);
        this.bikeType = bikeType;
    }
    void displayDetails() {
        System.out.println("Bike Details:");
        super.displayDetails();
        System.out.println("Bike Type: " + bikeType);
    }
}
public class VehicleInheritanceSystem {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 180, 4);
        Bike bike = new Bike("Yamaha", 120, "Sports");
        car.displayDetails();
        System.out.println();
        bike.displayDetails();
    }
}
