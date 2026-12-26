package services;

import java.util.List;
import java.util.Optional;

import enums.AvailabilityStatus;
import models.Driver;

public class FirstComeRideAssignmentStrategy implements RideAssignmentStrategy {
    @Override
    public Optional<Driver> getDriver(List<Driver> drivers){
        return drivers.stream()
        .filter(d -> d.getAvailabilityStatus() == AvailabilityStatus.AVAILABLE)
        .findFirst();
    }
}