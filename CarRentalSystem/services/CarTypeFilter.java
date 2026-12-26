package services;

import java.util.List;

import models.Car;

public class CarTypeFilter implements Filter {

    private String carType;

    public Filter next;

    public CarTypeFilter(String carType){
        this.carType = carType;
    }
    
    public List<Car> filter(List<Car> cars){
        List<Car> result = cars.stream()
        .filter(c -> c.getModel().equals(carType))
        .toList();
        if(next != null)    return next.filter(result);
        return result;
    }

    public void setNext(Filter filter){
        this.next = filter;
    }
}