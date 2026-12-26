package models;

public class Topic {
    private String topicId;
    private String topicName;
    private String content;

    public Topic(String topicId, String topicName){
        this.topicId = topicId;
        this.topicName = topicName;
    }

    public String getId(){
        return this.topicId;
    }

    public void setContent(String content){
        System.out.println("Topic Content updated");
        this.content = content;
    }

    public String getName(){
        return this.topicName;
    }

    public String getContent(){
        return this.content;
    }
}