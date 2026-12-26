package services;

import java.util.List;
import models.Post;
import repository.Repository;

public class ChronologicalFeedStrategy implements FeedStrategy {
    @Override
    public List<Post> getFeed(){
        return Repository.getInstance().getPosts();
    }
}