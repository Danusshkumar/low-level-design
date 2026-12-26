package controllers;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

import services.InvoiceService;
import services.PaymentStrategy;
import services.PaypalPaymentStrategy;
import models.Ticket;
import models.Room;
import models.Guest;

import enums.*;

public class HotelManagementSystem {
    private static HotelManagementSystem hotelManagementSystem = new HotelManagementSystem();
    private List<Room> rooms = new ArrayList<>();
    private List<Guest> guests = new ArrayList<>();
    private PaymentStrategy paymentStrategy = new PaypalPaymentStrategy();
    private Optional<Guest> currentGuest;

    private HotelManagementSystem(){
        rooms.add(new Room(RoomType.DELUXE, 1000));
        rooms.add(new Room(RoomType.STANDARD, 700));
        rooms.add(new Room(RoomType.SUITE, 2000));
        rooms.add(new Room(RoomType.DELUXE, 1000));
        rooms.add(new Room(RoomType.STANDARD, 700));
        rooms.add(new Room(RoomType.SUITE, 2000));
        rooms.add(new Room(RoomType.DELUXE, 1000));
        rooms.add(new Room(RoomType.STANDARD, 700));
        rooms.add(new Room(RoomType.SUITE, 2000));
    }

    public static HotelManagementSystem getInstance(){
        return hotelManagementSystem;
    }

    public void login(Guest guest){
        this.currentGuest = Optional.of(guest);
        guests.add(guest);
        System.out.println("Logged In");
    }

    public void logout(){
        this.currentGuest = Optional.empty();
        System.out.println("Logged out");
    }

    public Ticket reserve(RoomType roomType){
        Room room = rooms.stream()
        .filter(r -> r.getStatus() == RoomStatus.AVAILABLE)
        .filter(r -> r.getRoomType() == roomType)
        .findFirst().get();
        Ticket ticket = new Ticket(room);
        currentGuest.get().addTicket(ticket);
        return ticket;
    }

    public void cancel(Ticket ticket){
        ticket.updateStatus(ReservationStatus.CANCELLED);
        Room room = ticket.getRoom();
        room.setRoomStatus(RoomStatus.AVAILABLE);
        System.out.println("Ticket Cancelled");
    }

    public void checkin(Ticket ticket){
        ticket.updateStatus(ReservationStatus.CHECKED_IN);
        Room room = ticket.getRoom();
        room.setRoomStatus(RoomStatus.OCCUPIED);
        room.setGuest(currentGuest.get());
        System.out.println("Room Checked In");
    }

    public void checkout(Ticket ticket){
        ticket.updateStatus(ReservationStatus.CHECKED_OUT);
        Room room = ticket.getRoom();
        room.setRoomStatus(RoomStatus.AVAILABLE);
        System.out.println("Room Checked Out");
        doPayment(ticket.getBillAmount());
        InvoiceService.generateInvoice(ticket);
    }

    public void doPayment(int amount){
        paymentStrategy.doPayment(amount);
        System.out.println("Payment Successful");
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        System.out.println("Payment Strategy changed");
        this.paymentStrategy = paymentStrategy;
    }
}