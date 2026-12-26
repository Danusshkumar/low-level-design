import services.*;

public class Main {
    public static void main(String[] args){
        PaymentProcessor paymentProcessor = new PaymentProcessor();

        PaymentStrategy strategy = new CreditCardStrategy();
        paymentProcessor.setPaymentStrategy(strategy);
        paymentProcessor.processPayment(50);
        
        strategy = new PayPalStrategy();
        paymentProcessor.setPaymentStrategy(strategy);
        paymentProcessor.processPayment(100);

        strategy = new UPIStrategy();
        paymentProcessor.setPaymentStrategy(strategy);
        paymentProcessor.processPayment(150);

    }
}