import controller.TaskManager;

import java.util.List;
import java.util.ArrayList;

import models.*;
import enums.*;

public class Main {
    public static void main(String[] args){
        TaskManager taskManager = TaskManager.getTaskManager();
        User danusshkumar = new User("1", "Danusshkumar");
        User user2 = new User("2", "User2");
        taskManager.login(danusshkumar);
        taskManager.createTask(new Task(
            "1", "Resolve The Bug", "To resolved the bug 132", danusshkumar
        ));
        taskManager.assignTask("1", user2);
        taskManager.updatePriority("1", TaskPriority.HIGH);
        taskManager.updateStatus("1", TaskStatus.TODO);
        System.out.println("Printing tasks created by Danusshkumar:");
        System.out.println(taskManager.getTasks());
        taskManager.logout();

        taskManager.login(user2);
        taskManager.updateAssignedTaskStatus("1", TaskStatus.DONE);

        Filter filter = new Filter();
        filter.addAssignee(user2);
        filter.addTaskStatus(TaskStatus.DONE);
        Task myTask = taskManager.filter(filter).get(0);
        taskManager.comment(myTask, "Task completed, moved to DONE status");

        System.out.println("Printing Results from Filter:");
        System.out.println(taskManager.filter(filter));
        System.out.println("Printing Assigned Task of User2:");
        System.out.println(taskManager.getAssignedTasks());
        taskManager.logout();

    }
}