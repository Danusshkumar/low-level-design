package Singleton;

import services.*;

public class Main {
    public static void main(String[] args){
        NotificationService notificationService = new NotificationService();
        PaymentService paymentService = new PaymentService();
        UserService userService = new UserService();
        notificationService.sendNotification("Get 50% off on your first delivery");
        paymentService.doPayment(100);
        userService.login("Danusshkumar", "password");
    }
}
