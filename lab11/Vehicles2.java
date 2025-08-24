public class Vehicles2 {

    static class Engine {
        int horsePower;

        public Engine(int horsePower) {
            this.horsePower= horsePower;
        }
    }
    static class Vehicle {
        Engine engine;
        String brand;
        public Vehicle(String brand, Engine engine) {
            this.brand = brand;
            this.engine = engine;
        }
    
        public void startEngine() {
            System.out.printf("Starting engine...\n");
        }
    }

    static class Car extends Vehicle {
        int numDoors;

        public Car(String brand, int numDoors, Engine engine) {
            super(brand, engine);
            this.numDoors = numDoors;
        }

        @Override
        public void startEngine() {
            System.out.printf("Starting car with %d horsepowers\n", this.engine.horsePower);
        }
    }
    
    static class Bike extends Vehicle {
        boolean hasCarrier;

        public Bike(String brand, boolean hasCarrier, Engine engine) {
            super(brand, engine);
            this.hasCarrier = hasCarrier;
        }

        @Override
        public void startEngine() {
            System.out.printf("Starting bike with %d horsepowers\n", this.engine.horsePower);
        }
    }

    static class ElectricCar extends Car {
        int batteryCapacity;
        public ElectricCar(String brand, int numDoors, int batteryCapacity, Engine engine) {
            super(brand, numDoors, engine);
            this.batteryCapacity = batteryCapacity;
        }

        @Override
        public void startEngine() {
            System.out.printf("Starting electric car silently with %d horsepowers", this.engine.horsePower);
        }
    }

    public static void main(String[] args) {
        Engine carEngine = new Engine(150);
        Car myCar = new Car("Toyota", 4, carEngine);
        myCar.startEngine();

        Engine bikeEngine = new Engine(20);
        Bike myBike = new Bike("Yamaha", true, bikeEngine);
        myBike.startEngine();

        Engine electricCarEngine = new Engine(200);
        ElectricCar tesla = new ElectricCar("Tesla", 4, 75, electricCarEngine);
        tesla.startEngine();
    }
}


