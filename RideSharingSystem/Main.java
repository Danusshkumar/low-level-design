
import controllers.RideSharingSystem;
import models.Rider;
import services.UPIPaymentStrategy;
import models.Driver;

public class Main {
    public static void main(String[] args){
        RideSharingSystem rideSharingSystem = RideSharingSystem.getInstance();

        Rider rider1 = new Rider("Danusshkumar");
        Driver driver1 = new Driver("AnonyDriver1");
        driver1.goAvailable();
        rider1.requestRide("Main St", "Oak Ave");
        rider1.cancelRide();

        rider1.requestRide("Main St", "Oak Ave");
        driver1.acceptRide();
        driver1.completeRide();
        driver1.goOffline();

        rider1.requestRide("Oak Ave", "Main St");
        Driver driver2 = new Driver("AnonyDriver2");
        driver2.goAvailable();
        rider1.requestRide("Oak Ave", "Main St");
        driver2.rejectRide();

        driver1.goAvailable();
        rider1.requestRide("Oak Ave", "Main St");
        driver1.setPaymentStrategy(new UPIPaymentStrategy());
        driver1.acceptRide();

    }
}