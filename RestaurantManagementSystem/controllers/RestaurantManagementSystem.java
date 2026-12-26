package controllers;

import java.util.*;
import models.*;
import services.CashPaymentStrategy;
import services.PaymentStrategy;

public class RestaurantManagementSystem {

    private List<Table> tables = new ArrayList<>();
    private List<MenuItem> menuItems = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private PaymentStrategy paymentStrategy = new CashPaymentStrategy();
    private static RestaurantManagementSystem rms = new RestaurantManagementSystem();

    private RestaurantManagementSystem(){
        tables.add(new Table("1"));
        tables.add(new Table("2"));
        tables.add(new Table("3"));
        tables.add(new Table("4"));

        
        menuItems.add(new MenuItem("1", "Idli"));
        menuItems.add(new MenuItem("2", "Pongal"));
        menuItems.add(new MenuItem("3", "Poori"));
        menuItems.add(new MenuItem("4", "Vada"));
    }

    public static RestaurantManagementSystem getInstance(){
        return rms;
    }

    public Table reserve(User user, String tableId){
        Table table = tables.stream()
        .filter(t -> t.getId().equals(tableId))
        .findFirst()
        .get();
        table.setCurrentUser(user);
        return table;
    }

    public void order(User user, Table table, Order order){
        
    }

    public void addUser(User user){
        System.out.println("User added");
        this.users.add(user);
    }

    public void doPayment(int amount){
        paymentStrategy.doPayment(amount);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }
}