package services;

import java.util.List;

import enums.CarStatus;
import models.Car;

public class AvailabilityFilter implements Filter {

    private Filter next;

    public AvailabilityFilter(){

    }

    public List<Car> filter(List<Car> cars){
        List<Car> result = cars.stream()
        .filter(c -> c.getStatus() == CarStatus.AVAILABLE)
        .toList();
        if(next != null)    return next.filter(result);
        return result;
    }

    public void setNext(Filter filter){
        this.next = filter;
    }
}