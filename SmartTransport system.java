// Base class Vehicle
class Vehicle {
    String model;
    int capacity;

    public Vehicle(String model, int capacity) {
        this.model = model;
        this.capacity = capacity;
    }

    void displayInfo() {
        System.out.println("Model: " + model);
        System.out.println("Capacity: " + capacity);
    }

    final void companyPolicy() {
        System.out.println("Company Policy: All vehicles must be registered.");
    }

    boolean isLongRoute(int distance) {
        return distance > 500;
    }
}

// FourWheeler class
class FourWheeler extends Vehicle {
    public FourWheeler(String model, int capacity) {
        super(model, capacity);
    }
}

// Car class
class Car extends FourWheeler {
    public Car(String model, int capacity) {
        super(model, capacity);
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car");
    }
}

// ElectricCar class
class ElectricCar extends Car {
    int batteryCapacity;

    public ElectricCar(String model, int capacity, int batteryCapacity) {
        super(model, capacity);
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
    }
}

// Bus class
class Bus extends FourWheeler {
    public Bus(String model, int capacity) {
        super(model, capacity);
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Bus");
    }
}

// LuxuryBus class
final class LuxuryBus extends Bus {
    boolean acEnabled;

    public LuxuryBus(String model, int capacity, boolean acEnabled) {
        super(model, capacity);
        this.acEnabled = acEnabled;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("AC Enabled: " + acEnabled);
    }
}

// Bike class
class Bike extends Vehicle {
    public Bike(String model, int capacity) {
        super(model, capacity);
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Bike");
    }
}

// TransportService class
class TransportService {
    void calculateFare(int distance) {
        System.out.println("Fare for " + distance + " km: " + distance * 10);
    }

    void calculateFare(int distance, int passengers) {
        System.out.println("Fare for " + distance + " km with " + passengers + " passengers: " + distance * 10 * passengers);
    }

    void calculateFare(int distance, int passengers, boolean acEnabled) {
        if (acEnabled) {
            System.out.println("Fare for " + distance + " km with " + passengers + " passengers and AC enabled: " + distance * 15 * passengers);
        } else {
            calculateFare(distance, passengers);
        }
    }

    void calculateFareWithRouteCheck(Vehicle vehicle, int distance, int passengers, boolean acEnabled) {
        if (vehicle.isLongRoute(distance)) {
            System.out.println("Long route detected. Additional charges may apply.");
        }
        calculateFare(distance, passengers, acEnabled);
    }
}

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota Camry", 5);
        car.displayInfo();
        car.companyPolicy();

        ElectricCar electricCar = new ElectricCar("Tesla Model 3", 5, 75);
        electricCar.displayInfo();

        Bus bus = new Bus("Volvo B7R", 50);
        bus.displayInfo();

        LuxuryBus luxuryBus = new LuxuryBus("Mercedes-Benz Sprinter", 20, true);
        luxuryBus.displayInfo();

        Bike bike = new Bike("Honda CBR500R", 2);
        bike.displayInfo();

        TransportService transportService = new TransportService();
        transportService.calculateFareWithRouteCheck(car, 600, 4, false);
    }
}