package models;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerId;
    private String name;
    private String phNo;
    private String licenseNumber;
    private List<Ticket> tickets;

    public Customer(String customerId, String name, 
        String phNo, String licenseNumber
    ) {
        this.customerId = customerId;
        this.name = name;
        this.phNo = phNo;
        this.licenseNumber = licenseNumber;
        this.tickets = new ArrayList<>();
    }

    public void addTicket(Ticket ticket){
        tickets.add(ticket);
    }
}