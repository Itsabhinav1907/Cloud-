import java.util.ArrayList;
import java.util.List;

//Class to represent a Task
class Task {
    private String taskId;
    private int executionTime; // In some arbitrary unit, e.g., milliseconds

    public Task(String taskId, int executionTime) {
        this.taskId = taskId;
        this.executionTime = executionTime;
    }

    public String getTaskId() {
        return taskId;
    }

    public int getExecutionTime() {
        return executionTime;
    }
}

//Class to represent a Virtual Machine
class VirtualMachine {
    private String vmId;
    private int totalCpuUnits;
    private int usedCpuUnits;
    private List<Task> assignedTasks;

    public VirtualMachine(String vmId, int totalCpuUnits) {
        this.vmId = vmId;
        this.totalCpuUnits = totalCpuUnits;
        this.usedCpuUnits = 0;
        this.assignedTasks = new ArrayList<>();
    }

    public String getVmId() {
        return vmId;
    }

    public boolean canAllocate(Task task) {
        return (totalCpuUnits - usedCpuUnits) >= task.getExecutionTime();
    }

    public void allocateTask(Task task) {
        usedCpuUnits += task.getExecutionTime();
        assignedTasks.add(task);
    }

    public List<Task> getAssignedTasks() {
        return assignedTasks;
    }

    public int getUsedCpuUnits() {
        return usedCpuUnits;
    }

    public int getTotalCpuUnits() {
        return totalCpuUnits;
    }
}

public class RoundRobinLoadBalancer {

    public static void main(String[] args) {
        // Your name and registration number
        System.out.println("Name: Abhinav Singh");
        System.out.println("Registration No: 2362004\n");

        List<VirtualMachine> vms = new ArrayList<>();
        vms.add(new VirtualMachine("VM1", 200));
        vms.add(new VirtualMachine("VM2", 200));
        vms.add(new VirtualMachine("VM3", 200));

        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Task101", 50));
        tasks.add(new Task("Task102", 120));
        tasks.add(new Task("Task103", 70));
        tasks.add(new Task("Task104", 200));
        tasks.add(new Task("Task105", 90));
        tasks.add(new Task("Task106", 40));
        tasks.add(new Task("Task107", 150));
        tasks.add(new Task("Task108", 60));
        tasks.add(new Task("Task109", 110));
        tasks.add(new Task("Task110", 80));

        System.out.println("--- Task Allocation Log ---");
        int currentVmIndex = 0;

        for (Task task : tasks) {
            VirtualMachine vm = vms.get(currentVmIndex);
            
            if (vm.canAllocate(task)) {
                vm.allocateTask(task);
                System.out.println("Allocated Task " + task.getTaskId() + " (Time: " + task.getExecutionTime() + ") to " + vm.getVmId());
            } else {
                System.out.println("Failed to allocate Task " + task.getTaskId() + " (Time: " + task.getExecutionTime() + ") to " + vm.getVmId() + ". VM is full.");
            }
            
            currentVmIndex = (currentVmIndex + 1) % vms.size();
        }

        System.out.println("\n--- Final VM Status ---");
        for (VirtualMachine vm : vms) {
            System.out.println(vm.getVmId() + ": Used " + vm.getUsedCpuUnits() + "/" + vm.getTotalCpuUnits() + " CPU units. Available: " + (vm.getTotalCpuUnits() - vm.getUsedCpuUnits()) + ". Tasks: " + vm.getAssignedTasks().size());
        }
    }
}