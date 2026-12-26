package controllers;

import java.util.Optional;

import models.Driver;
import models.Ride;
import services.RideAssignmentService;
import services.RideAssignmentStrategy;

public class RideSharingSystem {
    private RideAssignmentService rideAssignmentService = RideAssignmentService.getInstance();
    private static RideSharingSystem rideSharingSystem = new RideSharingSystem();

    private RideSharingSystem(){

    }

    public static RideSharingSystem getInstance(){
        return rideSharingSystem;
    }

    public void assignDriver(Ride ride){
        ride.setPrice((int) (Math.random() * 100));
        Optional<Driver> driver = rideAssignmentService.getDriver(ride);
        if(driver.isEmpty()){
            System.out.println("No drivers currently available. Try again later");
        }
        else {
            System.out.println("You ride was assigned with " + driver.get().getUserName());
        }
    }

    public void setRideAssignmentStrategy(RideAssignmentStrategy rideAssignmentStrategy){
        System.out.println("Ride Assignment Strategy Set");
        rideAssignmentService.setRideAssignmentStrategy(rideAssignmentStrategy);
    }
}