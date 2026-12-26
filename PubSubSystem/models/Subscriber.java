package models;

public abstract class Subscriber {
    
    public boolean subscribe(Publisher publisher, String topicId){
        publisher.subscribe(this, topicId);
        return true;
    }
    public boolean unsubscribe(Publisher publisher, String topicId){
        publisher.unsubscribe(this, topicId);
        return true;
    }
    public abstract void consume(Message message);
}