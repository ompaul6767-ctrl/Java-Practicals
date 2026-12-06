abstract class Vehicle {
    String brand;
    String number;

    Vehicle(String brand, String number) {
        this.brand = brand;
        this.number = number;
    }

    abstract void displayDetails();
}

class Car extends Vehicle {
    int seats;

    Car(String brand, String number, int seats) {
        super(brand, number);
        this.seats = seats;
    }

    void displayDetails() {
        System.out.println("Car details");
        System.out.println("Brand: " + brand);
        System.out.println("Number: " + number);
        System.out.println("Seats: " + seats);
    }
}

class Bike extends Vehicle {
    int engineCC;

    Bike(String brand, String number, int engineCC) {
        super(brand, number);
        this.engineCC = engineCC;
    }

    void displayDetails() {
        System.out.println("Bike details");
        System.out.println("Brand: " + brand);
        System.out.println("Number: " + number);
        System.out.println("Engine CC: " + engineCC);
    }
}

class Truck extends Vehicle {
    int capacity;

    Truck(String brand, String number, int capacity) {
        super(brand, number);
        this.capacity = capacity;
    }

    void displayDetails() {
        System.out.println("Truck details");
        System.out.println("Brand: " + brand);
        System.out.println("Number: " + number);
        System.out.println("Capacity: " + capacity + " tons");
    }
}

public class VehicleDemo {
    public static void main(String[] args) {

        Vehicle v;

        v = new Car("Maruti", "MH12A1", 5);
        v.displayDetails();

        System.out.println();

        v = new Bike("Honda", "MH14E", 150);
        v.displayDetails();

        System.out.println();

        v = new Truck("Tata", "MH12F", 10);
        v.displayDetails();
    }
}