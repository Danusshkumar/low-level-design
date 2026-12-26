package models;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;
import java.util.UUID;

import enums.VehicleSize;

public class ParkingFloor {
    List<ParkingSlot> parkingSlots = new ArrayList<>();

    public ParkingFloor(){
        parkingSlots.add(new ParkingSlot(
            UUID.randomUUID().toString(), 
            VehicleSize.SMALL
        ));
        parkingSlots.add(new ParkingSlot(
            UUID.randomUUID().toString(), 
            VehicleSize.MEDIUM
        ));
        parkingSlots.add(new ParkingSlot(
            UUID.randomUUID().toString(), 
            VehicleSize.SMALL
        ));
        parkingSlots.add(new ParkingSlot(
            UUID.randomUUID().toString(), 
            VehicleSize.MEDIUM
        ));
    }

    public Optional<ParkingSlot> parkVehicle(Vehicle v){
        for(ParkingSlot slot : parkingSlots){
            if(!slot.isOccupied() && 
            slot.getType() == v.vehicleSize){
                slot.parkVehicle(v);
                return Optional.of(slot);
            }
        }
        return Optional.empty();
    }

    public void printLot(){
        for(ParkingSlot slot : parkingSlots){
            slot.printLot();
            System.out.print(" | ");
        }
        System.out.println();
    }
}