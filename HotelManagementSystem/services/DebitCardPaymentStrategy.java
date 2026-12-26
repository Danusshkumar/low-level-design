package services;

public class DebitCardPaymentStrategy implements PaymentStrategy {
    public void doPayment(int amount){
        System.out.println("Amount Rs. " + amount + " paid using Debit Card");
    }
}