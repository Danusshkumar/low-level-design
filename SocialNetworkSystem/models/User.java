package models;

import java.util.List;
import java.util.ArrayList;

public class User implements PostPublisher, PostSubscriber {
    private String userId;
    private String userName;
    private List<PostSubscriber> friends;
    private List<Post> posts;

    public User(String userId, String userName){
        this.userId = userId;
        this.userName = userName;
        this.friends = new ArrayList<>();
        this.posts = new ArrayList<>();
    }

    public void addFriend(User user){
        System.out.println("Friend added");
        this.friends.add(user);
    }

    public void post(Post post){
        System.out.println("User " + userName + " posted a new post");
        posts.add(post);
        notifySubscribers(post);
    }

    @Override
    public void notifySubscribers(Post post){
        for(PostSubscriber user : friends){
            user.consume(post);
        }
    }

    @Override
    public void consume(Post post){
        System.out.println("One of your friend posted a post: " + post.getPostContent());

    }
}