package models;

import java.util.Date;

import enums.CarStatus;

public class Car {
    private String carId;
    private String model;
    private Date assembledDate;
    private String registrationNo;
    private int rentalPrice;
    private CarStatus carStatus;

    public Car(String carId, String model, Date assembledDate,
        String registrationNo, int rentalPrice){
            this.carId = carId;
            this.model = model;
            this.assembledDate = assembledDate;
            this.registrationNo = registrationNo;
            this.rentalPrice = rentalPrice;
            this.carStatus = CarStatus.AVAILABLE;
    }

    public String getId(){
        return this.carId;
    }

    public CarStatus getStatus(){
        return this.carStatus;
    }

    public void setStatus(CarStatus carStatus){
        this.carStatus = carStatus;
    }

    public String getModel(){
        return this.model;
    }

    public int getRentalPrice(){
        return this.rentalPrice;
    }

}