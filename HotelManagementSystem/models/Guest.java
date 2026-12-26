package models;

import java.util.List;
import java.util.ArrayList;

public class Guest {
    private String id;
    private String name;
    private List<Ticket> tickets = new ArrayList<>();

    public Guest(String id, String name){
        this.id = id;
        this.name = name;
    }

    public void addTicket(Ticket ticket){
        this.tickets.add(ticket);
    }
}