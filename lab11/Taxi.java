import java.util.LinkedList;
import java.util.Queue;

class Passenger {
    private String name;
    private String destination;
    private DispatchCenter dispatchCenter;

    public Passenger(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public String getDestination() {
        return this.destination;
    }

    public void requestRide(String destination, DispatchCenter dispatchCenter) {
        this.destination = destination;
        this.dispatchCenter = dispatchCenter;
        System.out.printf("Passenger %s requested a ride to %s.\n", this.name, this.destination);
    }
}

public class Taxi {
    private String taxiID;
    private boolean available;
    private DispatchCenter dispatchCenter;
    private Passenger assignedPassenger;

    public Taxi(String taxiID) {
        this.taxiID = taxiID;
    }

    public String getTaxiID() {
        return this.taxiID;
    }

    public Passenger getAssignedPassenger() {
        return assignedPassenger;
    }

    public void setDispatchCenter(DispatchCenter dispatchCenter) {
        this.dispatchCenter = dispatchCenter;
    }

    public void setAvailable(boolean available) {
        this.available = available;
        if (available) {
            System.out.printf("Taxi %s is now available.\n", taxiID);
        }
    }

    public void assignPassenger(Passenger passenger) {
        this.assignedPassenger = passenger;
    }

    public void respondToRide(boolean accept) {
        if (this.assignedPassenger == null) {
            return;
        }

        if (accept) {
            System.out.printf("Taxi %s accepted the ride to %s.\n", this.taxiID, assignedPassenger.getDestination());

            this.available = false;
            this.assignedPassenger = null;
        }

        else {
            System.out.printf("Taxi %s rejected the ride to %s.\n", this.taxiID, assignedPassenger.getDestination());
            dispatchCenter.reassignPassenger(this.assignedPassenger, this);
            this.assignedPassenger = null;
        }
    }
}

class DispatchCenter {
    private Queue<Passenger> passengerQueue = new LinkedList<>();
    private Queue<Taxi> taxiQueue = new LinkedList<>();

    public void addPassenger(Passenger passenger) {
        passengerQueue.add(passenger);
        assignRides();
    }

    public void addTaxi(Taxi taxi) {
        taxi.setDispatchCenter(this);
        taxiQueue.add(taxi);
        assignRides();
    }

    private void assignRides() {
        while (!passengerQueue.isEmpty() && !taxiQueue.isEmpty()) {
            Passenger passenger = passengerQueue.poll();
            Taxi taxi = taxiQueue.poll();
            taxi.assignPassenger(passenger);
            System.out.printf("Dispatch assigned Taxi %s to passenger %s.\n", taxi.getTaxiID(), passenger.getName());
        }
    }

    public void reassignPassenger(Passenger passenger, Taxi rejectingTaxi) {
        taxiQueue.add(rejectingTaxi);

        if (!taxiQueue.isEmpty()) {
            Taxi nextTaxi = taxiQueue.poll();
            nextTaxi.assignPassenger(passenger);
            System.out.printf("Dispatch assigned taxi %s to passenger %s.\n", nextTaxi.getTaxiID(), passenger.getName());
        }

        else {
            passengerQueue.add(passenger);
        }
    }
}

class Main {
    public static void main(String[] args) {
        DispatchCenter dispatchCenter = new DispatchCenter();
        Passenger alice = new Passenger("Alice");
        Passenger bob = new Passenger("Bob");

        Taxi taxi1 = new Taxi("Taxi-01");
	    Taxi taxi2 = new Taxi("Taxi-02");
	    Taxi taxi3 = new Taxi("Taxi-03");

        dispatchCenter.addTaxi(taxi1);
        dispatchCenter.addTaxi(taxi2);
        dispatchCenter.addTaxi(taxi3);

        alice.requestRide("Airport", dispatchCenter);
        bob.requestRide("Downtown", dispatchCenter);
        taxi1.setAvailable(true);
        taxi2.setAvailable(true);
        taxi3.setAvailable(true);

        taxi1.respondToRide(true); // Accept the ride
        taxi2.respondToRide(false); // Reject the ride
        taxi3.respondToRide(true); // Accept the rejected ride
    }
}















            
