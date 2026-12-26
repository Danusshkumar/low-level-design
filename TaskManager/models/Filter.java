package models;

import enums.TaskPriority;
import enums.TaskStatus;

public class Filter {
    public TaskPriority taskPriority;
    public TaskStatus taskStatus;
    public User assignee;

    public Filter addPriority(TaskPriority taskPriority){
        this.taskPriority = taskPriority;
        return this;
    }

    public Filter addTaskStatus(TaskStatus taskStatus){
        this.taskStatus = taskStatus;
        return this;
    }

    public Filter addAssignee(User assignee){
        this.assignee = assignee;
        return this;
    }
}