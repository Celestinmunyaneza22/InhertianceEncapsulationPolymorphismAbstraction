class Vehicle {
    Vehicle() {
        System.out.println("Vehicle constructor called.");
    }
}

class Bike extends Vehicle {
    Bike() {
        super(); // Calls Vehicle constructor
        System.out.println("Bike constructor called.");
    }
}
public class InheritanceCons {
    public static void main(String[] args) {
        Bike b = new Bike();
    }
}
