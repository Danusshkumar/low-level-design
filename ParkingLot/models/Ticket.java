package models;

import java.sql.Timestamp;

import enums.VehicleSize;

public class Ticket {
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;
    private Timestamp entryTime;
    private Timestamp exitTime;

    public Ticket(Vehicle v, ParkingSlot p, Timestamp e){
        this.vehicle = v;
        this.parkingSlot = p;
        this.entryTime = e;
    }

    public void setExitTime(Timestamp t){
        this.exitTime = t;
    }

    public ParkingSlot getSlot(){
        return parkingSlot;
    }

    public long getDuration(){
        return exitTime.getTime() - entryTime.getTime() + 1000;
    }

    public VehicleSize getVehicleSize(){
        return vehicle.vehicleSize;
    }
}