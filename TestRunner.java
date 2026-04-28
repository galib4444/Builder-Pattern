public class TestRunner {
    public static void main(String[] args) {
        testGamingComputerBuildsCorrectly();
        testOfficeComputerBuildsCorrectly();
        System.out.println("All tests passed.");
    }

    // Test 1: Gaming computer has the expected CPU and RAM
    public static void testGamingComputerBuildsCorrectly() {
        Director director = new Director(new GamingComputerBuilder());
        Computer gamingPC = director.buildGamingComputer();

        assert gamingPC.getCpu().equals("Intel Core i9") : "CPU mismatch";
        assert gamingPC.getRam() == 32 : "RAM mismatch";
        System.out.println("Test 1 passed: Gaming computer built correctly.");
    }

    // Test 2: Office computer has lower RAM than gaming computer
    public static void testOfficeComputerBuildsCorrectly() {
        Director director = new Director(new GamingComputerBuilder());
        Computer officePC = director.buildOfficeComputer();

        assert officePC.getCpu().equals("Intel Core i5") : "CPU mismatch";
        assert officePC.getRam() == 16 : "RAM mismatch";
        System.out.println("Test 2 passed: Office computer built correctly.");
    }
}
