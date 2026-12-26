
import java.util.List;

import controllers.CarRentalSystem;
import models.Customer;
import models.Car;
import models.Ticket;
import services.Filter;
import services.CarTypeFilter;
import services.AvailabilityFilter;
import services.PriceRangeFilter;

public class Main {
    public static void main(String[] args){
        CarRentalSystem carRentalSystem = CarRentalSystem.getInstance();
        Customer customer1 = carRentalSystem.addCustomer("1", 
        "Danusshkumar", "23425243235", "234242432");
        Customer customer2 = carRentalSystem.addCustomer("2", 
        "user2", "2342524342345", "23423423");
        Ticket ticket1 = carRentalSystem.reserveCar("Suzuki", customer1);
        carRentalSystem.rent(ticket1);
        Filter filter1 = new CarTypeFilter("Suzuki");
        Filter filter2 = new PriceRangeFilter(2000, 5000);
        Filter filter3 = new AvailabilityFilter();
        filter1.setNext(filter2);
        filter2.setNext(filter3);
        List<Car> filteredCars = carRentalSystem.filter(filter1);
        System.out.println("Filtered Cars: ");
        for(Car car :filteredCars){
            System.out.println(car.getModel() + " " + car.getId());
        }
        carRentalSystem.giveback(ticket1);
        Ticket ticket2 = carRentalSystem.reserveCar("Audi", customer2);
        carRentalSystem.cancel(ticket2);
        List<Car> filteredCars2 = carRentalSystem.filter(filter1);
        System.out.println("Filtered Cars: ");
        for(Car car : filteredCars2){
            System.out.println(car.getModel() + " " + car.getId());
        }
    }
}