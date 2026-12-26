package models;

import java.util.UUID;

public class Comment {
    public String commentId;
    public String comment;
    public User commentedBy;

    public Comment(String comment, User commentedBy){
        this.commentId = UUID.randomUUID().toString();
        this.comment = comment;
        this.commentedBy = commentedBy;
    }

    @Override
    public String toString(){
        return "Comment(" +
        "comment: " + comment + 
        ")";
    }
}