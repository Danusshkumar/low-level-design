package models;

import java.util.UUID;

import enums.RideStatus;

public class Ride {
    public String rideId;
    private RideStatus rideStatus;
    public String pickupLocation;
    public String dropLocation;
    private int price;
    
    public Ride(String pickupLocation, String dropLocation){
        this.rideId = UUID.randomUUID().toString();
        this.rideStatus = RideStatus.REQUESTED;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
    }

    public int getPrice(){
        return this.price;
    }

    public void setPrice(int price){
        this.price = price;
    }

    public RideStatus getRideStatus(){
        return this.rideStatus;
    }
    
    public void setRideStatus(RideStatus rideStatus){
        this.rideStatus = rideStatus;
    }
}