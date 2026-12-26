package services;

import models.Ticket;

public class FlatFeeStrategy implements FeeStrategy {
    public long calculateFee(Ticket t){
        return t.getDuration() * 2;
    }
}