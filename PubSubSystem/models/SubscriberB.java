package models;

public class SubscriberB extends Subscriber {
    
    @Override
    public void consume(Message message){
        System.out.println("Notification Received from Publisher: ");
        System.out.println("Processing the message with messageId: " + message.getId());
    }
}