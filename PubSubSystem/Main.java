import models.*;

public class Main {
    public static void main(String[] args){
        Publisher publisher = new CorePublisher();
        publisher.addTopic(new Topic("1", "Kafka"));
        Subscriber subscriberA1 = new SubscriberA();
        subscriberA1.subscribe(publisher, "1");
        SubscriberB subscriberB1 = new SubscriberB();
        subscriberB1.subscribe(publisher, "1");
        publisher.changeTopic("1", "Kafka is a technology");
        subscriberB1.unsubscribe(publisher, "1");
        publisher.changeTopic("1", "Kafka is built with Java");
    }
}