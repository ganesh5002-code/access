class Vehicle {
    int speed;
    String mode;
    
    void StartingEngine() {
        System.out.println("Starting the engine for the vehicle...");
    }

    void acceleration() {
        System.out.println("Accelerating the vehicle at the standard speed.");
    }

    void acceleration(int speed) {
        System.out.println("Accelerating the vehicle at " + speed + " km/h.");
    }

    void acceleration(int speed, String mode) {
        System.out.println("Accelerating the vehicle at " + speed + " km/h in " + mode + " mode.");
    }
}

class Car extends Vehicle {
    @Override
    void StartingEngine() {
        System.out.println("Pushing the start button of the car to start the car engine.");
    }
    void acceleration(int speed, String mode) {
        System.out.println("Accelerating the car at " + speed + " km/h in " + mode + " mode.");
    }
}

class main4 {
    public static void main(String[] args) {
        Vehicle vh = new Vehicle();
        vh.StartingEngine();
        vh.acceleration();
        vh.acceleration(80);
        vh.acceleration(120, "Sport");

        Car c = new Car();
        c.StartingEngine();
        c.acceleration(100, "Cruise");
    }
}
