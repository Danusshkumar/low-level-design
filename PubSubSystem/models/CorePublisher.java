package models;

import java.util.Map;
import java.util.concurrent.Executors;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;

public class CorePublisher implements Publisher{

    private Map<Topic,List<Subscriber>> topicSubscriberMap = new HashMap<>();
    
    @Override
    public boolean subscribe(Subscriber subscriber, String topicId){
        Topic topic = topicSubscriberMap.keySet().stream()
        .filter(t -> t.getId().equals(topicId))
        .findFirst()
        .get();
        List<Subscriber> subscriberList = topicSubscriberMap.getOrDefault(topic, new ArrayList<>());
        subscriberList.add(subscriber);
        return true;
    }

    @Override
    public boolean unsubscribe(Subscriber subscriber, String topicId){
        Topic topic = topicSubscriberMap.keySet().stream()
        .filter(t -> t.getId().equals(topicId))
        .findFirst()
        .get();
        List<Subscriber> subscriberList = topicSubscriberMap.getOrDefault(topic, new ArrayList<>());
        subscriberList.remove(subscriber);
        return true;
    }

    public void addTopic(Topic topic){
        this.topicSubscriberMap.put(topic, new ArrayList<>());
    }

    public void changeTopic(String topicId, String content){
        Topic topic = this.topicSubscriberMap.keySet().stream()
        .filter(t -> t.getId().equals(topicId))
        .findFirst().get();
        topic.setContent(content);
        notifySubscribers(topic);
    }

    @Override
    public void notifySubscribers(Topic topic){
        List<Subscriber> subscribers = topicSubscriberMap.get(topic);
        String messageBody = "Content Updated: " + topic.getName()
        + "'s content updated as "
        + topic.getContent();
        ExecutorService pool = Executors.newFixedThreadPool(subscribers.size());
        for(Subscriber subscriber : subscribers){
            pool.submit(() -> subscriber.consume(new Message(messageBody)));
        }
    }
}