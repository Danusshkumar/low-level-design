package models;
import java.util.UUID;

public class Message {
    private String messageId;
    private String message;

    public Message(String message){
        this.messageId = UUID.randomUUID().toString();
        this.message = message;
    }

    public String getId(){
        return this.messageId;
    }

    public String getMessage(){
        return message;
    }
}