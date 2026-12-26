package services;

public class CashPaymentStrategy implements PaymentStrategy{
    @Override
    public boolean doPayment(int amt){
        System.out.println("Rs. " + amt + " paid using Cash");
        return true;
    }
}