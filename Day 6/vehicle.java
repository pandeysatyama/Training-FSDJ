public class vehicle {
    
}
class Vehicle {
    String brand;
    int wheels;

    void showDetails() {
        System.out.println("Brand: " + brand + ", Wheels: " + wheels);
    }
}

class Bike extends Vehicle {
    Bike() {
        brand = "Honda";
        wheels = 2;
    }
}

class Car extends Vehicle {
    Car() {
        brand = "Toyota";
        wheels = 4;
    }
}

class Truck extends Vehicle {
    Truck() {
        brand = "Tata";
        wheels = 6;
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Bike bike = new Bike();
        Car car = new Car();
        Truck truck = new Truck();

        System.out.println("Bike Details:");
        bike.showDetails();

        System.out.println("Car Details:");
        car.showDetails();

        System.out.println("Truck Details:");
        truck.showDetails();
    }
}