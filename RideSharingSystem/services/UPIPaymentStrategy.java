package services;

public class UPIPaymentStrategy implements PaymentStrategy{
    @Override
    public boolean doPayment(int amt){
        System.out.println("Rs. " + amt + " paid using UPI");
        return true;
    }
}