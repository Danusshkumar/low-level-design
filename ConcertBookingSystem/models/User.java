package models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String userName;
    private List<Ticket> tickets = new ArrayList<>();

    public User(String userId, String userName){
        this.userId = userId;
        this.userName = userName;
    }

    public void confirm(Ticket ticket){
        System.out.println("Ticket confirmed");
        this.tickets.add(ticket);
    }
}