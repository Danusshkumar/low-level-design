package models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Comment implements Commentable {

    private String commentId;
    private String comment;
    private User commentedBy;
    private List<Comment> comments;

    public Comment(String comment, User commentedBy){
        this.commentId = UUID.randomUUID().toString();
        this.comment = comment;
        this.commentedBy = commentedBy;
        this.comments = new ArrayList<>();
    }

    public String getComment(){
        return this.comment;
    }

    public List<Comment> getComments(){
        return this.comments;
    }

    @Override
    public void comment(String comment, User commentedBy){
        System.out.println("Commented on the comment with Comment ID: " + commentId);
        this.comments.add(new Comment(comment, commentedBy));
    }
}