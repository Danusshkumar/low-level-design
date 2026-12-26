package models;

import enums.VehicleSize;

public class ParkingSlot {
    String slotId;
    boolean isOccupied = false;
    VehicleSize slotSize;

    ParkingSlot(String slotId, VehicleSize slotSize){
        this.slotId = slotId;
        this.slotSize = slotSize;
    }

    public boolean isOccupied(){
        return isOccupied;
    }

    public VehicleSize getType(){
        return this.slotSize;
    }

    public boolean parkVehicle(Vehicle v){
        if(v.vehicleSize == slotSize){
            System.out.println("Parked at " + slotId);
            isOccupied = true;
            return true;
        }
        return false;
    }

    public boolean unparkVehicle(){
        isOccupied = false;
        return true;
    }

    public void printLot(){
        System.out.print(this.slotId + " " + this.isOccupied + " " + this.slotSize);
    }
}