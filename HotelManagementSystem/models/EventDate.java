package models;

import java.util.Date;

import enums.ReservationStatus;

public class EventDate {
    private ReservationStatus event;
    private Date date;

    public EventDate(ReservationStatus event){
        this.event = event;
        this.date = new Date();
    }
}
