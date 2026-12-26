package controllers;

import java.util.List;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

import services.FeeStrategy;
import services.FlatFeeStrategy;
import models.ParkingFloor;
import models.Vehicle;
import models.Ticket;
import models.ParkingSlot;


public class ParkingLot {
    private FeeStrategy feeStrategy = new FlatFeeStrategy();
    private List<ParkingFloor> floors = new ArrayList<>();
    private Map<Vehicle, Ticket> activeTickets = new HashMap<>();
    private static ParkingLot parkingLot = new ParkingLot();

    private ParkingLot(){
        floors.add(new ParkingFloor());
        floors.add(new ParkingFloor());
        floors.add(new ParkingFloor());
    }

    public static ParkingLot geParkingLot(){
        return parkingLot;
    }

    public long calculateFee(Ticket t){
        return feeStrategy.calculateFee(t);
    }

    public void setFeeStrategy(FeeStrategy feeStrategy){
        this.feeStrategy = feeStrategy;
    }

    public Optional<Ticket> parkVehicle(Vehicle v){
        for(ParkingFloor floor : floors){
            Optional<ParkingSlot> slot = floor.parkVehicle(v);
            if(slot.isPresent()){
                Ticket t = new Ticket(v, slot.get(),
                 new Timestamp(System.currentTimeMillis()));
                activeTickets.put(v, t);
                return Optional.of(t);
            }
        }
        return Optional.empty();
    }

    public boolean unparkVehicle(Ticket t){
        t.setExitTime(new Timestamp(System.currentTimeMillis()));
        return t.getSlot().unparkVehicle();
    }

    public void printLot(){
        System.out.println("Parking Lot:");
        for(ParkingFloor floor : floors){
            System.out.println("Floor:");
            floor.printLot();
            System.out.println();
        }
    }
}