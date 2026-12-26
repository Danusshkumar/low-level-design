import java.util.List;

import controllers.SocialNetworkSystem;
import models.Commentable;
import models.Post;
import models.User;

public class Main {
    public static void main(String[] args){
        SocialNetworkSystem socialNetworkSystem = SocialNetworkSystem.getInstance();

        User user1 = socialNetworkSystem.addUser("1", "Danussh");
        User user2 = socialNetworkSystem.addUser("2", "User2");
        User user3 = socialNetworkSystem.addUser("3", "User3");
        User user4 = socialNetworkSystem.addUser("4", "User4");

        socialNetworkSystem.addMutualFriend(user1, user2);
        socialNetworkSystem.addMutualFriend(user1, user3);
        socialNetworkSystem.addMutualFriend(user1, user4);

        socialNetworkSystem.post(user1, new Post("1", 
            "Hi, I am user1. Excited to see u all here"
        ));
        socialNetworkSystem.post(user2, new Post("2", 
            "Hi there, I am user2 doing so and so work"
        ));
        socialNetworkSystem.post(user3, new Post("2", 
            "Hi there, I am user3 doing so and so work"
        ));
        socialNetworkSystem.post(user4, new Post("2", 
            "Hi there, I am user4 doing so and so work"
        ));
        
        List<Post> posts = socialNetworkSystem.getFeed(user1);
        Post post1 = posts.get(1);
        socialNetworkSystem.comment(post1, "Hi user2, nice to see you", user1);

        Commentable comment = post1.getComments().get(0);
        socialNetworkSystem.comment(comment, "Thanks Danussh", user2);
        
    }
}