package models;

import enums.VehicleSize;

public abstract class Vehicle {
    String vehicleNo;
    VehicleSize vehicleSize;

    Vehicle(String vehicleNo, VehicleSize vehicleSize){
        this.vehicleNo = vehicleNo;
        this.vehicleSize = vehicleSize;
    }
}