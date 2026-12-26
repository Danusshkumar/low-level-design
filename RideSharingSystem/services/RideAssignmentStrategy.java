package services;

import java.util.List;
import java.util.Optional;

import models.Driver;

public interface RideAssignmentStrategy {
    public Optional<Driver> getDriver(List<Driver> drivers);
}