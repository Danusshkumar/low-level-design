package models;

import java.util.UUID;

import enums.SeatType;

public class Seat {
    private String seatId;
    private SeatType seatType;
    private boolean isAvailable;

    public Seat(SeatType seatType){
        this.seatId = UUID.randomUUID().toString();
        this.seatType = seatType;
        this.isAvailable = true;
    }

    public void setAvailable(boolean isAvailable){
        this.isAvailable = isAvailable;
    }

    public boolean isAvailable(){
        return this.isAvailable;
    }

    public SeatType getSeatType(){
        return this.seatType;
    }
}