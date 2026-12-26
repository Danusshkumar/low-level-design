package services;

public class PaypalPaymentStrategy implements PaymentStrategy {
    public void doPayment(int amount){
        System.out.println("Amount Rs. " + amount + " paid using Paypal");
    }
}