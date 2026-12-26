package services;

public class CashPaymentStrategy implements PaymentStrategy {
    @Override
    public void doPayment(int amount){
        System.out.println("Rs. " + amount + " paid using cash");
    }
}