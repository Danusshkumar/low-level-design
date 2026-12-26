package models;

public interface Publisher {
    public boolean subscribe(Subscriber s, String topicId);
    public boolean unsubscribe(Subscriber s, String topicId);
    public void addTopic(Topic topic);
    public void changeTopic(String topicId, String content);
    public void notifySubscribers(Topic topic);
}