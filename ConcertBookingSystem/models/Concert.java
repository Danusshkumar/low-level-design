package models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import enums.SeatType;

public class Concert {
    private String concertId;
    public String name;
    public Date date;
    public String venue;
    private List<Seat> seats = new ArrayList<>();

    public Concert(String concertId, String name, String venue){
        this.concertId = concertId;
        this.name = name;
        this.date = new Date();
        this.venue = venue;
        seats.add(new Seat(SeatType.VIP));
        seats.add(new Seat(SeatType.ECONOMY));
        seats.add(new Seat(SeatType.ECONOMY));
        seats.add(new Seat(SeatType.STANDARD));
        seats.add(new Seat(SeatType.STANDARD));
    }

    public String getId(){
        return this.concertId;
    }

    public Optional<Seat> getSeat(SeatType seatType){
        return seats.stream()
        .filter(s -> (s.getSeatType() == seatType && s.isAvailable()))
        .findFirst();
    }
}