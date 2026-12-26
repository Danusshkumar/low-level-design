package repository;

import java.util.List;
import java.util.ArrayList;

import models.User;
import models.Post;

public class Repository {
    private static Repository repository = new Repository();
    private List<User> users = new ArrayList<>();
    private List<Post> posts = new ArrayList<>();

    private Repository(){
        
    }

    public static Repository getInstance(){
        return repository;
    }

    public void addPost(Post post){
        this.posts.add(post);
    }

    public void addUser(User user){
        this.users.add(user);
    }

    public List<User> getUsers(){
        return users;
    }

    public List<Post> getPosts(){
        return posts;
    }
}