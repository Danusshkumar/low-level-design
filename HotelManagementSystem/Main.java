import controllers.HotelManagementSystem;
import enums.*;
import models.*;
import services.DebitCardPaymentStrategy;

public class Main {
    public static void main(String[] args){
        HotelManagementSystem hms = HotelManagementSystem.getInstance();
        hms.login(new Guest("1", "Danusshkumar"));
        Ticket ticket1 = hms.reserve(RoomType.DELUXE);
        hms.cancel(ticket1);
        Ticket ticket2 = hms.reserve(RoomType.STANDARD);
        hms.checkin(ticket2);
        hms.checkout(ticket2);
        hms.logout();

        hms.login(new Guest("2", "User2"));
        hms.setPaymentStrategy(new DebitCardPaymentStrategy());
        Ticket ticket3 = hms.reserve(RoomType.SUITE);
        hms.checkin(ticket3);
        hms.checkout(ticket3);
        hms.logout();
    }
}