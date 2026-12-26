package services;

import models.Ticket;

public class InvoiceService {
    public static void generateInvoice(Ticket ticket){
        System.out.println("Ticket Id: " + ticket.getId());
        System.out.println("Room: " + ticket.getRoom());
        System.out.println("Price: " + ticket.getBillAmount());
    }
}