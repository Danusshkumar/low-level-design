package services;

public class PayPalPaymentStrategy implements PaymentStrategy {
    @Override
    public void doPayment(int amount){
        System.out.println("Rs. " + amount + " paid using paypal");
    }
}