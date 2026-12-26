package controllers;

import java.util.List;

import models.Commentable;
import models.Post;
import models.User;
import repository.Repository;
import services.ChronologicalFeedStrategy;
import services.FeedStrategy;

public class SocialNetworkSystem {
    public Repository repository = Repository.getInstance();
    public FeedStrategy feedStrategy = new ChronologicalFeedStrategy();
    private static SocialNetworkSystem socialNetworkSystem = new SocialNetworkSystem();

    private SocialNetworkSystem(){}

    public static SocialNetworkSystem getInstance(){
        return socialNetworkSystem;
    }

    public User addUser(String userId, String userName){
        User user = new User(userId, userName);
        repository.addUser(user);
        System.out.println("User added");
        return user;
    }

    public void post(User user, Post post){
        repository.addPost(post);
        user.post(post);
    }

    public void comment(Commentable commentable, String comment, User user) {
        commentable.comment(comment, user);
    }

    public void setFeedStrategy(FeedStrategy feedStrategy){
        this.feedStrategy = feedStrategy;
    }

    public List<Post> getFeed(User user){
        return feedStrategy.getFeed();
    }

    public void addMutualFriend(User user1, User user2){
        user1.addFriend(user2);
        user2.addFriend(user1);
        System.out.println("Friends added mutually");
    }

}