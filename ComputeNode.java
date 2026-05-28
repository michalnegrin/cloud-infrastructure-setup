public class ComputeNode extends CloudResource {
    private int cpuCores;

    public ComputeNode(String resourceId, int cpuCores) {
        super(resourceId);
        this.cpuCores = cpuCores;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Allocating " + gigabytes +
                " GB RAM for compute inference tasks.");

        System.out.println("CPU cores: " + getCpuCores());
    }

    @Override
    public String generateHealthReport() {
        return isActive
                ? "Compute node is Healthy"
                : "Compute node is Offline";
    }

    @Override
    public int getUptime() {
        return 24;
    }

    public int getCpuCores() {
        return cpuCores;
    }
}