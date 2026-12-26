package services;

import models.Ticket;

public class SizeFeeStrategy implements FeeStrategy {

    @Override
    public long calculateFee(Ticket t){
        switch(t.getVehicleSize()){
            case SMALL:
                return t.getDuration() * 2;
            case MEDIUM:
                return t.getDuration() * 5;
            default:
                return 0;
        }
    }
}