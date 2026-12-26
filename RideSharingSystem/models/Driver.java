package models;

import java.util.Optional;

import enums.AvailabilityStatus;
import enums.RideStatus;
import services.CashPaymentStrategy;
import services.PaymentStrategy;
import services.RideAssignmentService;

public class Driver extends User {

    private AvailabilityStatus availabilityStatus;
    private Optional<Ride> currentRide;
    private RideAssignmentService rideAssignmentService = RideAssignmentService.getInstance();
    private PaymentStrategy paymentStrategy = new CashPaymentStrategy();

    public Driver(String name){
        super(name);
        currentRide = Optional.empty();
        availabilityStatus = AvailabilityStatus.OFFLINE;
        rideAssignmentService.subscribe(this);
    }

    public void notifyDriver(Ride ride){
        this.currentRide = Optional.of(ride);
        System.out.println("Hi " + name + ", you was assigned with a ride");
    }

    public AvailabilityStatus getAvailabilityStatus(){
        return this.availabilityStatus;
    }

    public void viewRide(){
        if(currentRide.isPresent()){
            System.out.println(currentRide.get());
        }
        else {
            System.out.println("No Ride Available");
        }
    }

    public void acceptRide(){
        if(currentRide.isPresent()){
            this.availabilityStatus = AvailabilityStatus.ON_TRIP;
            currentRide.get().setRideStatus(RideStatus.ON_GOING);
            System.out.println("Ride accepted by " + name);
        }
    }

    public void rejectRide(){
        if(currentRide.isPresent()){
            this.availabilityStatus = AvailabilityStatus.AVAILABLE;
            currentRide.get().setRideStatus(RideStatus.CANCELLED);
            System.out.println("Ride rejected by " + name);
        }
    }

    public void completeRide(){
        if(currentRide.isPresent()){
            this.availabilityStatus = AvailabilityStatus.AVAILABLE;
            currentRide.get().setRideStatus(RideStatus.COMPLETED);
            System.out.println("Ride Completed");
            paymentStrategy.doPayment(currentRide.get().getPrice());
        }
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        System.out.println("Driver " + name + " changed payment strategy");
        this.paymentStrategy = paymentStrategy;
    }

    public void goOffline(){
        this.availabilityStatus = AvailabilityStatus.OFFLINE;
        System.out.println("Driver " + name + " went Offline");
    }

    public void goAvailable(){
        this.availabilityStatus = AvailabilityStatus.AVAILABLE;
        System.out.println("Driver " + name + " available Now");
    }
}