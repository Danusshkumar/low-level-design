package services;

import java.util.List;

import models.Car;

public interface Filter {
    public List<Car> filter(List<Car> cars);
    public void setNext(Filter filter);
}