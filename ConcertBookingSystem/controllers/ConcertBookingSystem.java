package controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import enums.SeatType;
import enums.TicketStatus;
import models.Concert;
import models.Seat;
import models.Ticket;
import models.User;

public class ConcertBookingSystem {
    private List<Concert> concerts = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private static ConcertBookingSystem instance = new ConcertBookingSystem();

    private ConcertBookingSystem(){
        concerts.add(new Concert("1", "Rahman Concert", "V1"));
        concerts.add(new Concert("2", "Anirudha", "V2"));
    }

    public static ConcertBookingSystem getInstance(){
        return instance;
    }

    public User addUser(String userId, String userName){
        User user = new User(userId, userName);
        this.users.add(user);
        return user;
    }

    public Optional<Ticket> confirm(User user, String concertId, SeatType seatType){
        Concert concert = concerts.stream()
        .filter(c -> c.getId().equals(concertId))
        .findFirst().get();
        Optional<Seat> seat = concert.getSeat(seatType);
        if(seat.isPresent()){
            System.out.println("Ticket confirmed");
            seat.get().setAvailable(false);
            Ticket ticket = new Ticket(seat.get());
            user.confirm(ticket);
            return Optional.of(ticket);        
        }
        System.out.println("Seat not available");
        return Optional.empty();
    }

    public void cancel(Ticket ticket){
        Seat seat = ticket.getSeat();
        seat.setAvailable(true);
        ticket.setTicketStatus(TicketStatus.CANCELLED);
        System.out.println("Ticket cancelled");
    }

}