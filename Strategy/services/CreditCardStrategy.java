package services;

public class CreditCardStrategy implements PaymentStrategy {
    @Override
    public boolean doPayment(int amount){
        System.out.println("Rs. " + amount + " payment processed through Credit Card");
        return true;
    }
}