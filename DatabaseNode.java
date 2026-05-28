public class DatabaseNode extends CloudResource {
    private int storageCapacityGb;

    public DatabaseNode(String resourceId,
                        int storageCapacityGb) {

        super(resourceId);
        this.storageCapacityGb = storageCapacityGb;
    }

    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Reserving " + gigabytes +
                " GB RAM for database indexing.");

        System.out.println("Storage capacity: " +
                getStorageCapacityGb() + " GB");
    }

    @Override
    public String generateHealthReport() {
        return isActive
                ? "Database node is Healthy"
                : "Database node is Offline";
    }

    @Override
    public int getUptime() {
        return 48;
    }

    public int getStorageCapacityGb() {
        return storageCapacityGb;
    }
}