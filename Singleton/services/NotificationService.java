package services;

public class NotificationService {
    public boolean sendNotification(String message) {
        System.out.println(message + " message sent");
        LoggerService logger = LoggerService.getLogger();
        logger.log("Notification Sent");
        return true;
    }
}