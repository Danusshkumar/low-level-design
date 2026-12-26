package services;

public class CashPaymentStrategy implements PaymentStrategy {
    public void doPayment(int amount){
        System.out.println("Rs. " + amount + " paid by cash");
    }
}