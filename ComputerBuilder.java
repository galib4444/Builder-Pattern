public interface ComputerBuilder {
    ComputerBuilder setCpu(String cpu);
    ComputerBuilder setRam(int ram);
    ComputerBuilder setStorage(int storage);
    ComputerBuilder setGpu(String gpu);
    ComputerBuilder setWifi(boolean hasWifi);
    Computer build();
}
