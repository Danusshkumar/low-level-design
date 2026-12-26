package services;

public class PaymentService {
    public boolean doPayment(int amount) {
        System.out.println("payment for Rs." + amount + " successful");
        LoggerService logger = LoggerService.getLogger();
        logger.log("Payment successful");
        return true;
    }
}