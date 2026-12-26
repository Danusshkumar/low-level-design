package models;

import java.util.List;
import java.util.UUID;
import java.util.ArrayList;
import enums.ReservationStatus;
import enums.RoomType;

public class Ticket {
    private String ticketId;
    private Room room;
    private ReservationStatus reservationStatus;
    private List<EventDate> eventDate = new ArrayList<>();
    private int billAmount = 0;

    public Ticket(Room room){
        this.ticketId = UUID.randomUUID().toString();
        this.room = room;
        this.billAmount = room.getPrice();
        this.reservationStatus = ReservationStatus.CONFIRMED;
        eventDate.add(new EventDate(reservationStatus));
    }


    public void updateStatus(ReservationStatus reservationStatus){
        this.reservationStatus = reservationStatus;
        eventDate.add(new EventDate(reservationStatus));
    }

    public String getId(){
        return this.ticketId;
    }

    public Room getRoom(){
        return this.room;
    }

    public int getBillAmount(){
        return this.billAmount;
    }
}