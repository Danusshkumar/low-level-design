package models;

import java.util.ArrayList;
import java.util.List;

import controllers.RideSharingSystem;
import enums.RideStatus;

public class Rider extends User {

    private List<Ride> rides = new ArrayList<>();

    public void requestRide(String pickupLocation, String dropLocation){
        Ride ride = new Ride(pickupLocation, dropLocation);
        rides.add(ride);
        RideSharingSystem.getInstance().assignDriver(ride);
    }

    public void cancelRide(){
        rides.get(rides.size() - 1).setRideStatus(RideStatus.CANCELLED);
        System.out.println("Ride Cancelled Successfully");
    }

    public Rider(String name){
        super(name);
    }
}