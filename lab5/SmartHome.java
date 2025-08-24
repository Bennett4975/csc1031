import java.util.ArrayList;
import java.util.List;


class SmartHome {
    static class Appliance {
        private String brand;
        private double powerConsumption;
        private boolean isOn = false;

        public Appliance(String brand, double powerConsumption) {
            this.brand = brand;
            this.powerConsumption = powerConsumption;
        }


        public void turnOn() {
            this.isOn = true;
            System.out.println("Turning on " + this.brand + " appliance");
        }

        public void turnOff() {
            this.isOn = false;
            System.out.println("Turning off " + this.brand + " appliance");
        }

        public String getBrand() {
            return this.brand;

        }

        public double getPowerConsumption() {
            return this.powerConsumption;
        }

    }

    static class WashingMachine extends Appliance {
        private int drumSize;

        public WashingMachine(String brand, double powerConsumption, int drumSize) {
            super(brand, powerConsumption);
            this.drumSize = drumSize;
        }

        public void washClothes() {
            System.out.println("Washing clothes in a " + this.getBrand() + " washing machine");

        }

        public int getDrumSize() {
            return this.drumSize;
        }

    }

    static class Refrigerator extends Appliance {
        private double temperature;

        public Refrigerator(String brand, double powerConsumption, double temperature) {
            super(brand, powerConsumption);
            this.temperature = temperature;
        }

        public void coolItems() {
            System.out.println("Cooling items in a " + this.getBrand() + " refrigerator at " + this.temperature + "°C");
        }

        public void setTemperature(double temp) {
            this.temperature = temp;
        }

        public double getTemperature() {
            return this.temperature;
        }
    }

    static class SmartWashingMachine extends WashingMachine {
        private boolean hasWiFi;
        private boolean connected = false;

        public SmartWashingMachine(String brand, double powerConsumption, int drumSize, boolean hasWiFi) {
            super(brand, powerConsumption, drumSize);
            this.hasWiFi = hasWiFi;

        }

        public void connectToWiFi() {
            if (this.hasWiFi) {
                this.connected = true;
                System.out.println("Smart Washing Machine connected to WiFi");
            }
            else {
                System.out.println("This washing machine does not support WiFi");
            }

        }
        public boolean hasWiFi() {
            return this.hasWiFi;
        }

    }
}
