package models;

import java.util.UUID;

public class User {
    protected String userId;
    protected String name;

    public User(String name){
        this.userId = UUID.randomUUID().toString();
        this.name = name;
    }

    public String getUserName(){
        return this.name;
    }

    public void setUserName(String name){
        this.name = name;
    }

    public String getId(){
        return this.userId;
    }
    
}