package models;

import java.util.UUID;

import enums.TicketStatus;

public class Ticket {
    private String ticketId;
    private Customer customer;
    private Car car;
    private TicketStatus ticketStatus;

    public Ticket(Customer customer,Car car){
        this.ticketId = UUID.randomUUID().toString();
        this.customer = customer;
        this.car = car;
        this.ticketStatus = TicketStatus.RESERVED;
    }

    public void setStatus(TicketStatus ticketStatus){
        this.ticketStatus = ticketStatus;
    }

    public Car getCar(){
        return this.car;
    }
}