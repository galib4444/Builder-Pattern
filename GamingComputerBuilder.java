public class GamingComputerBuilder implements ComputerBuilder {
    private String cpu;
    private int ram;
    private int storage;
    private String gpu;
    private boolean hasWifi;

    @Override
    public ComputerBuilder setCpu(String cpu) {
        this.cpu = cpu;
        return this;
    }

    @Override
    public ComputerBuilder setRam(int ram) {
        this.ram = ram;
        return this;
    }

    @Override
    public ComputerBuilder setStorage(int storage) {
        this.storage = storage;
        return this;
    }

    @Override
    public ComputerBuilder setGpu(String gpu) {
        this.gpu = gpu;
        return this;
    }

    @Override
    public ComputerBuilder setWifi(boolean hasWifi) {
        this.hasWifi = hasWifi;
        return this;
    }

    @Override
    public Computer build() {
        return new Computer(cpu, ram, storage, gpu, hasWifi);
    }
}
