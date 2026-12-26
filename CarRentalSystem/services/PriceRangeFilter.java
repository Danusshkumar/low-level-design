package services;

import java.util.List;

import models.Car;

public class PriceRangeFilter implements Filter {

    private int low;
    private int high;

    private Filter next = new AvailabilityFilter();

    public PriceRangeFilter(int low, int high){
        this.low = low;
        this.high = high;
    }

    public List<Car> filter(List<Car> cars){
        List<Car> result = cars.stream()
        .filter(c -> c.getRentalPrice() >= low && c.getRentalPrice() <= high)
        .toList();
        if(next != null)    return next.filter(result);
        return result;
    }

    public void setNext(Filter filter){
        this.next = filter;
    }
}