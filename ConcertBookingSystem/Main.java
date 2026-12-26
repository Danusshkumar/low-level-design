import java.util.Optional;

import controllers.ConcertBookingSystem;
import enums.SeatType;
import models.Ticket;
import models.User;

public class Main {
    public static void main(String[] args){
        ConcertBookingSystem cbs = ConcertBookingSystem.getInstance();
        User user = cbs.addUser("1", "Danusshkumar");
        Optional<Ticket> ticket1 = cbs.confirm(user, "1", SeatType.ECONOMY);
        if(ticket1.isPresent()){
            cbs.cancel(ticket1.get());
        }
        Optional<Ticket> ticket2 = cbs.confirm(user, "1", SeatType.VIP);

        User user2 = cbs.addUser("2", "User2");
        Optional<Ticket> ticket3 = cbs.confirm(user2, "1", SeatType.VIP);
        if(ticket3.isEmpty()){
            System.out.println("No tickets available");
        }

    }
}