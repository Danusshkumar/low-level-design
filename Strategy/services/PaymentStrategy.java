package services;

public interface PaymentStrategy {
    public boolean doPayment(int amount);
}