package services;

public class UPIStrategy implements PaymentStrategy {
    @Override
    public boolean doPayment(int amount){
        System.out.println("Rs. " + amount + " payment processed through UPI");
        return true;
    }
}