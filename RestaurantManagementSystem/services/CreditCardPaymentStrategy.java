package services;

public class CreditCardPaymentStrategy implements PaymentStrategy {
    public void doPayment(int amount){
        System.out.println("Rs. " + amount + " paid using credit card");
    }
}