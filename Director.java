public class Director {
    private ComputerBuilder builder;

    public Director(ComputerBuilder builder) {
        this.builder = builder;
    }

    public Computer buildGamingComputer() {
        return builder
            .setCpu("Intel Core i9")
            .setRam(32)
            .setStorage(2000)
            .setGpu("NVIDIA RTX 4090")
            .setWifi(true)
            .build();
    }

    public Computer buildOfficeComputer() {
        return builder
            .setCpu("Intel Core i5")
            .setRam(16)
            .setStorage(512)
            .setGpu("Intel Integrated Graphics")
            .setWifi(true)
            .build();
    }
}
