package models;

import java.util.ArrayList;
import java.util.List;

public class Post implements Commentable {

    private String postId;
    private String postContent;
    private List<Comment> comments;

    public Post(String postId, String postContent){
        this.postId = postId;
        this.postContent = postContent;
        this.comments = new ArrayList<>();
    }

    public String getPostContent(){
        return this.postContent;
    }

    public List<Comment> getComments(){
        return this.comments;
    }

    @Override
    public void comment(String comment, User commentedBy){
        System.out.println("Commented on the post with post ID: " + postId);
        this.comments.add(new Comment(comment, commentedBy));
    }
}