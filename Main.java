public class Main {
    public static void main(String[] args) {
        Director director = new Director(new GamingComputerBuilder());

        Computer gamingPC = director.buildGamingComputer();
        System.out.println("Gaming PC: " + gamingPC);

        Director director2 = new Director(new GamingComputerBuilder());
        Computer officePC = director2.buildOfficeComputer();
        System.out.println("Office PC: " + officePC);
    }
}
