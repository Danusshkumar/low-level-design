import controllers.ParkingLot;
import enums.VehicleSize;
import models.*;
import services.SizeFeeStrategy;

import java.util.Optional;

public class Main {
    public static void main(String[] args){
        ParkingLot parkingLot = ParkingLot.geParkingLot();

        Optional<Ticket> t1 = parkingLot.parkVehicle(new Bike("TN-52", VehicleSize.SMALL));
        parkingLot.unparkVehicle(t1.get());
        System.out.println(parkingLot.calculateFee(t1.get()));
        parkingLot.printLot();

        Optional<Ticket> t2 = parkingLot.parkVehicle(new Car("TN-58", VehicleSize.MEDIUM));
        Optional<Ticket> t3 = parkingLot.parkVehicle(new Car("TN-60", VehicleSize.SMALL));
        Optional<Ticket> t4 = parkingLot.parkVehicle(new Car("TN-62", VehicleSize.MEDIUM));
        parkingLot.printLot();
        parkingLot.unparkVehicle(t2.get());
        parkingLot.unparkVehicle(t3.get());
        parkingLot.unparkVehicle(t4.get());
        parkingLot.printLot();
        System.out.println(parkingLot.calculateFee(t1.get()));
        System.out.println(parkingLot.calculateFee(t2.get()));
        System.out.println(parkingLot.calculateFee(t3.get()));
        parkingLot.setFeeStrategy(new SizeFeeStrategy());
        System.out.println(parkingLot.calculateFee(t4.get()));
    }
}