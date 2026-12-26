package controllers;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import enums.CarStatus;
import enums.TicketStatus;
import models.Car;
import models.Customer;
import models.Ticket;
import services.CashPaymentStrategy;
import services.Filter;
import services.PaymentStrategy;

public class CarRentalSystem {
    private List<Car> cars = new ArrayList<>();
    private List<Customer> customers = new ArrayList<>();
    private PaymentStrategy paymentStrategy = new CashPaymentStrategy();
    private static CarRentalSystem carRentalSystem = new CarRentalSystem();

    private CarRentalSystem(){
        cars.add(new Car("1", "Suzuki", new Date(), "TN234N2342", 4000));
        cars.add(new Car("2", "Audi", new Date(), "TN234N2343", 15000));
        cars.add(new Car("3", "Suzuki", new Date(), "TN234N2348", 4000));
    }

    public static CarRentalSystem getInstance(){
        return carRentalSystem;
    }

    public Customer addCustomer(String customerId, String customerName,
        String phNo, String licenseNumber
    ){
        Customer customer = new Customer(customerId, customerName, phNo, licenseNumber);
        customers.add(customer);
        return customer;
    }

    public Ticket reserveCar(String model, Customer customer){
        Car car = cars.stream()
        .filter(c -> c.getModel().equals(model))
        .filter(c -> c.getStatus() == CarStatus.AVAILABLE)
        .findFirst().get();
        Ticket ticket = new Ticket(customer, car);
        customer.addTicket(ticket);
        car.setStatus(CarStatus.RESERVED);
        System.out.println("Car Reserved");
        return ticket;
    }

    public void rent(Ticket ticket){
        ticket.setStatus(TicketStatus.RENTED);
        Car car = ticket.getCar();
        car.setStatus(CarStatus.OCCUPIED);
        System.out.println("Rented");
    }

    public void giveback(Ticket ticket){
        ticket.setStatus(TicketStatus.RETURNED);
        Car car = ticket.getCar();
        car.setStatus(CarStatus.AVAILABLE);
        System.out.println("Gave back");
        this.doPayment(car.getRentalPrice());
    }

    public void doPayment(int amount){
        paymentStrategy.doPayment(amount);
    }

    public void cancel(Ticket ticket){
        ticket.setStatus(TicketStatus.CANCELLED);
        Car car = ticket.getCar();
        car.setStatus(CarStatus.AVAILABLE);
        System.out.println("Cancelled");
    }

    public List<Car> filter(Filter filter){
        return filter.filter(cars);
    }
}