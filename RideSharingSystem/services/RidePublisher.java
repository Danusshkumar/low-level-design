package services;

import models.Driver;

public interface RidePublisher {
    public void subscribe(Driver driver);
    public void unsubscribe(Driver driver);
}