package models;

import java.util.List;
import java.util.ArrayList;

import enums.OrderStatus;

public class Order {
    private OrderStatus orderStatus;
    private List<OrderItem> orderItems = new ArrayList<>();

    public Order(){
        this.orderStatus = OrderStatus.PLACED;
    }

    public void addOrderItem(OrderItem item){
        this.orderItems.add(item);
    }

}