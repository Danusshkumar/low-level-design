package models;

import java.util.UUID;

import enums.TicketStatus;

public class Ticket {
    private String ticketId;
    private Seat seat;
    private TicketStatus ticketStatus;

    public Ticket(Seat seat){
        this.ticketId = UUID.randomUUID().toString();
        this.seat = seat;
        this.ticketStatus = TicketStatus.CONFIRMED;
    }

    public TicketStatus getTicketStatus(){
        return this.ticketStatus;
    }

    public void setTicketStatus(TicketStatus ticketStatus){
        this.ticketStatus = ticketStatus;
    }

    public Seat getSeat(){
        return this.seat;
    }
}