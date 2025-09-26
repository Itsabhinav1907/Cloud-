import java.util.*;

class Task {
    int id;
    int ExecutionTime;

    public Task(int id, int ExecutionTime) {
        this.id = id;
        this.ExecutionTime = ExecutionTime;
    }

    public void execute() {
        System.out.println("execute task id:" + id + "| time required:" + ExecutionTime + "ms");
        try {
            Thread.sleep(ExecutionTime);
        } catch (InterruptedException e) {
            System.out.println("task execution interrupted");
        }
        System.out.println("Task id:" + id + " completed.\n");
    }
}

class CloudServer {
    Queue<Task> taskQueue = new LinkedList<>();

    public void SubmitTask(Task task) {
        taskQueue.add(task);
        System.out.println("Task id " + task.id + " submitted to cloud");
    }

    public void executeAllTasks() {
        System.out.println("\nCloud execution started..\n");
        while (!taskQueue.isEmpty()) {
            Task task = taskQueue.poll();
            task.execute();
        }
        System.out.println("Cloud execution finished");
    }
}

public class SimpleCloudSimulator {
    public static void main(String args[]) {
          
        // Your name and registration number
        System.out.println("Name: Abhinav Singh");
        System.out.println("Registration No: 2362004\n");

        CloudServer cloud = new CloudServer();
        Task task1 = new Task(1, 1000);
        Task task2 = new Task(2, 1500);
        Task task3 = new Task(3, 500);
 
        cloud.SubmitTask(task1);
        cloud.SubmitTask(task2);
        cloud.SubmitTask(task3);

        cloud.executeAllTasks();
    }
}