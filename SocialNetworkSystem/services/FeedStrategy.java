package services;

import java.util.List;
import models.Post;

public interface FeedStrategy {
    public List<Post> getFeed();
}