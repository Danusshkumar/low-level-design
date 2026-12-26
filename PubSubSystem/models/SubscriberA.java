package models;

public class SubscriberA extends Subscriber {
    
    @Override
    public void consume(Message message){
        System.out.println("Message Received: " + message.getMessage());
    }
}