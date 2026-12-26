package services;

import java.util.List;
import java.util.ArrayList;

import models.Filter;
import models.Task;


public class FilterService {


    public static List<Task> filter(Filter filter, List<Task> tasks){
        List<Task> results = new ArrayList<>();
        if(filter.taskStatus != null){
            results = tasks.stream()
            .filter(t -> t.taskStatus == filter.taskStatus)
            .toList();
        }
        if(filter.taskPriority != null){
            results = results.stream()
            .filter(t -> t.taskPriority == filter.taskPriority)
            .toList();
        }
        if(filter.assignee != null){
            results = results.stream()
            .filter(t -> t.assignedTo == filter.assignee)
            .toList();
        }
        return results;
    }
}