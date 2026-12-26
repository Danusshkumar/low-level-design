package services;

public class PayPalStrategy implements PaymentStrategy {
    @Override
    public boolean doPayment(int amount){
        System.out.println("Rs. " + amount + " payment processed through PayPal");
        return true;
    }
}