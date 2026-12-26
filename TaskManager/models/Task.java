package models;

import java.util.List;
import java.util.ArrayList;

import enums.TaskPriority;
import enums.TaskStatus;

public class Task {
    public String taskId;
    public String taskName;
    public String description;
    public TaskPriority taskPriority;
    public TaskStatus taskStatus;
    public User createdBy;
    public User assignedTo;
    public List<Comment> comments = new ArrayList<>();

    public Task(String taskId, String taskName, String description,
    User createdBy){
        this.taskId = taskId;
        this.taskName = taskName;
        this.description = description;
        this.createdBy = createdBy;
    }

    public void assignTo(User assignee){
        this.assignedTo = assignee;
        System.out.println("Task Assigned Successfully");
    }

    public void updateStatus(TaskStatus taskStatus){
        this.taskStatus = taskStatus;
        System.out.println("Task Status Updated");
    }

    public void updatePriority(TaskPriority taskPriority){
        this.taskPriority = taskPriority;
        System.out.println("Task Priority Updated");
    }

    public void addComment(Comment c){
        this.comments.add(c);
        System.out.println("Comment Added");
    }

    @Override
    public String toString(){
        return "Task (" + 
        "taskId: " + taskId + ",\n" + 
        "taskName: " + taskName + ",\n" +
        "taskDescription: " + description + ",\n" + 
        "priority: " + taskPriority + ",\n" + 
        "taskStatus: " + taskStatus + ", \n" + 
        "createdBy: " + createdBy + ", \n" + 
        "assignedTo: " + assignedTo + ", \n" + 
        "comment: " + comments
        + ")";
    }
}