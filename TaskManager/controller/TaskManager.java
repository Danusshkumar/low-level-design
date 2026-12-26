package controller;
import enums.TaskPriority;
import enums.TaskStatus;

import java.util.List;
import java.util.ArrayList;

import models.*;
import services.FilterService;

public class TaskManager {
    private List<User> users = new ArrayList<>();
    private List<Task> tasks = new ArrayList<>();
    private static TaskManager taskManager = new TaskManager();
    private User currentUser;

    private TaskManager(){
    }
    
    public static TaskManager getTaskManager(){
        return taskManager;
    }

    public void login(User user){
        users.add(user);
        this.currentUser = user;
        System.out.println("Logged in");
    }

    public void logout(){
        System.out.println("Logged out");
    }

    public void createTask(Task t){
        tasks.add(t);
        currentUser.createTask(t);
    }

    public void assignTask(String taskId, User assignee){
        currentUser.assignTask(taskId, assignee);
        Task task = tasks.stream()
        .filter(t -> t.taskId == taskId).findFirst().get();
        assignee.assignTaskSelf(task);
    }

    public void updateStatus(String taskId, TaskStatus taskStatus){
        currentUser.updateStatus(taskId, taskStatus);
    }

    public void updateAssignedTaskStatus(String taskId, TaskStatus taskStatus){
        currentUser.updateAssignedTaskStatus(taskId, taskStatus);
    }

    public void updatePriority(String taskId, TaskPriority taskPriority){
        currentUser.updatePriority(taskId, taskPriority);
    }

    public void comment(Task task, String comment){
        task.addComment(new Comment(comment, currentUser));
    }

    public List<Task> filter(Filter filter){
        return FilterService.filter(filter, tasks);
    }

    public List<Task> getTasks(){
        return currentUser.getTasks();
    }

    public List<Task> getAssignedTasks(){
        return currentUser.getAssignedTasks();
    } 
    
}