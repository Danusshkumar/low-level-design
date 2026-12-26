package services;

import models.Ticket;

public interface FeeStrategy {
    public long calculateFee(Ticket t);
}