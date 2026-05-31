class Vehicle {

    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {

    void drive() {
        System.out.println("Car drives on road");
    }
}

public class single_level {

    public static void main(String[] args) {

        Car c1 = new Car();

        c1.start();
        c1.drive();
    }
}