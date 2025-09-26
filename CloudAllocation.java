import java.util.ArrayList;
import java.util.List;

class CloudTask {
    String taskId;
    int requiredCpuUnits;

    public CloudTask(String taskId, int requiredCpuUnits) {
        this.taskId = taskId;
        this.requiredCpuUnits = requiredCpuUnits;
    }
}

class CloudHost {
    String hostId;
    int totalCpuUnits;
    int usedCpuUnits;

    public CloudHost(String hostId, int totalCpuUnits) {
        this.hostId = hostId;
        this.totalCpuUnits = totalCpuUnits;
        this.usedCpuUnits = 0;
    }

    public boolean canAllocate(CloudTask task) {
        return (totalCpuUnits - usedCpuUnits) >= task.requiredCpuUnits;
    }
  
    public void allocateTask(CloudTask task) {
        usedCpuUnits += task.requiredCpuUnits;
    }
}

public class CloudAllocation {
    public static void main(String[] args) {
        // Your name and registration number
        System.out.println("Name: Abhinav Singh");
        System.out.println("Registration No: 2362004\n");

        // Using generics for type safety (as previously discussed and corrected)
        List<CloudHost> hosts = new ArrayList<>();
        hosts.add(new CloudHost("HostA", 100));
        hosts.add(new CloudHost("HostB", 150));
        hosts.add(new CloudHost("HostC", 80));

        List<CloudTask> tasks = new ArrayList<>();
        tasks.add(new CloudTask("Task1", 30));
        tasks.add(new CloudTask("Task2", 70));
        tasks.add(new CloudTask("Task3", 60));
        tasks.add(new CloudTask("Task4", 120));
        tasks.add(new CloudTask("Task5", 40));

        System.out.println("--- Task Allocation Log ---");
        for (CloudTask task : tasks) { // Using enhanced for-loop for simplicity
            boolean allocated = false;
            for (CloudHost host : hosts) { // Using enhanced for-loop for simplicity
                if (host.canAllocate(task)) {
                    host.allocateTask(task);
                    System.out.println("Allocated " + task.taskId + " (CPU: " + task.requiredCpuUnits + ") to " + host.hostId);
                    allocated = true;
                    break;
                }
            }
            if (!allocated) {
                System.out.println("Failed to allocate " + task.taskId + " (CPU: " + task.requiredCpuUnits + ")");
            }
        }

        System.out.println("\n--- Final Host Status ---");
        for (CloudHost host : hosts) { // Using enhanced for-loop for simplicity
            System.out.println(host.hostId + ": Used " + host.usedCpuUnits + "/" + host.totalCpuUnits + " CPU units. Available: " + (host.totalCpuUnits - host.usedCpuUnits));
        }
    }
}