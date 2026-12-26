package models;

public class Video {
    public String content;
    public Video(String content){
        this.content = content;
    }

    public void setContent(String content){
        this.content = content;
    }

    public String getContent(){
        return this.content;
    }

    public String toString(){
        return "Video Content: " + content;
    }
}