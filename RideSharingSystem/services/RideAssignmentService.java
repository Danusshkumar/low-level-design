package services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import models.Driver;
import models.Ride;

public class RideAssignmentService implements RidePublisher {
    private static RideAssignmentService rideAssignmentService = new RideAssignmentService();
    private List<Driver> drivers = new ArrayList<>(); 
    private RideAssignmentStrategy rideAssignmentStrategy = new FirstComeRideAssignmentStrategy();

    private RideAssignmentService(){

    }

    public static RideAssignmentService getInstance(){
        return rideAssignmentService;
    }

    public void subscribe(Driver driver){
        this.drivers.add(driver);
    }

    public void unsubscribe(Driver driver){
        this.drivers.remove(driver);
    }

    public void setRideAssignmentStrategy(RideAssignmentStrategy rideAssignmentStrategy){
        this.rideAssignmentStrategy = rideAssignmentStrategy;
    }

    public Optional<Driver> getDriver(Ride ride){
        Optional<Driver> driver = rideAssignmentStrategy.getDriver(drivers);
        if(driver.isPresent()){
            driver.get().notifyDriver(ride);
        }
        return driver;
    }

}