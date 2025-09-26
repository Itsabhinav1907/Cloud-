import java.util.ArrayList;
import java.util.List;

class VirtualMachine {
    String vmId;
    int requiredCpuUnits;

    public VirtualMachine(String vmId, int requiredCpuUnits) {
        this.vmId = vmId;
        this.requiredCpuUnits = requiredCpuUnits;
    }
}

class CloudHost {
    String hostId;
    int totalCpuUnits;
    int usedCpuUnits;
    List<VirtualMachine> vms = new ArrayList<>();

    public CloudHost(String hostId, int totalCpuUnits) {
        this.hostId = hostId;
        this.totalCpuUnits = totalCpuUnits;
        this.usedCpuUnits = 0;
    }

    public boolean canAllocate(VirtualMachine vm) {
        return (totalCpuUnits - usedCpuUnits) >= vm.requiredCpuUnits;
    }

    public void allocateVm(VirtualMachine vm) {
        usedCpuUnits += vm.requiredCpuUnits;
        vms.add(vm);
    }
}

public class CloudSimulation {
    public static void main(String[] args) {
        System.out.println("Name: Abhinav Singh");
        System.out.println("Registration No: 2362004\n");

        List<CloudHost> hosts = new ArrayList<>();
        hosts.add(new CloudHost("Host1", 8));
        hosts.add(new CloudHost("Host2", 8));

        List<VirtualMachine> vms = new ArrayList<>();
        vms.add(new VirtualMachine("VM101", 3));
        vms.add(new VirtualMachine("VM102", 5));
        vms.add(new VirtualMachine("VM103", 2));
        vms.add(new VirtualMachine("VM104", 4));
        vms.add(new VirtualMachine("VM105", 7));
        vms.add(new VirtualMachine("VM106", 1));

        System.out.println("--- VM Allocation Log ---");
        for (VirtualMachine vm : vms) {
            boolean allocated = false;
            for (CloudHost host : hosts) {
                if (host.canAllocate(vm)) {
                    host.allocateVm(vm);
                    System.out.println("Allocated " + vm.vmId + " (CPU: " + vm.requiredCpuUnits + ") to " + host.hostId);
                    allocated = true;
                    break;
                }
            }
            if (!allocated) {
                System.out.println("Failed to allocate " + vm.vmId + " (CPU: " + vm.requiredCpuUnits + ")");
            }
        }

        System.out.println("\n--- Final Host Status ---");
        for (CloudHost host : hosts) {
            System.out.println(host.hostId + ": Used " + host.usedCpuUnits + "/" + host.totalCpuUnits + " CPU units. Available: " + (host.totalCpuUnits - host.usedCpuUnits));
        }
    }
}