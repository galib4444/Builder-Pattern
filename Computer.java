public class Computer {
    private String cpu;
    private int ram;
    private int storage;
    private String gpu;
    private boolean hasWifi;

    public Computer(String cpu, int ram, int storage, String gpu, boolean hasWifi) {
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.gpu = gpu;
        this.hasWifi = hasWifi;
    }

    public String getCpu() { return cpu; }
    public int getRam() { return ram; }
    public int getStorage() { return storage; }
    public String getGpu() { return gpu; }
    public boolean isWifi() { return hasWifi; }

    @Override
    public String toString() {
        return "Computer [cpu=" + cpu + ", ram=" + ram + "GB, storage=" + storage + "GB, gpu=" + gpu + ", wifi=" + hasWifi + "]";
    }
}
