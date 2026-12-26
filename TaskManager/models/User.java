package models;

import java.util.List;
import java.util.ArrayList;

import enums.TaskPriority;
import enums.TaskStatus;

public class User {
    private String userId;
    private String userName;
    private List<Task> tasksOwned = new ArrayList<>();
    private List<Task> tasksAssigned = new ArrayList<>();

    public User(String userId, String userName){
        this.userId = userId;
        this.userName = userName;
    }

    public void createTask(Task task){
        this.tasksOwned.add(task);
        System.out.println("Task Created");
    }

    public void assignTaskSelf(Task task){
        this.tasksAssigned.add(task);
        System.out.println("Task assigned to "+ userName + " successfully"); 
    }

    public void assignTask(String taskId, User assignee){
        Task task = this.tasksOwned.stream()
        .filter(t -> t.taskId.equals(taskId))
        .findFirst().get();
        task.assignTo(assignee);
    }

    public void updateStatus(String taskId, TaskStatus taskStatus){
        Task task = this.tasksOwned.stream()
        .filter(t -> t.taskId.equals(taskId))
        .findFirst().get();
        task.updateStatus(taskStatus);
    }

    public void updateAssignedTaskStatus(String taskId, TaskStatus taskStatus){
        Task task = this.tasksAssigned.stream()
        .filter(t -> t.taskId.equals(taskId))
        .findFirst().get();
        task.updateStatus(taskStatus);
    }

    public void updatePriority(String taskId, TaskPriority taskPriority){
        Task task = this.tasksOwned.stream()
        .filter(t -> t.taskId.equals(taskId))
        .findFirst().get();
        task.updatePriority(taskPriority);
    }

    public List<Task> getAssignedTasks(){
        return this.tasksAssigned;
    }

    public List<Task> getTasks(){
        return this.tasksOwned;
    }

    @Override
    public String toString(){
        return "User(" + userName + ")";
    }
}