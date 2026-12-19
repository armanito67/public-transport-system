public class Main {
    public static void main(String[] args) {
        System.out.println("=== PUBLIC TRANSPORT MANAGEMENT SYSTEM ===");

        // Create bus objects
        Bus bus1 = new Bus(1, "12", 40, "Alex Johnson");
        Bus bus2 = new Bus(2, "25", 55, "Michael Brown");

        System.out.println("\n--- BUSES ---");
        bus1.displayInfo();
        bus2.displayInfo();

        System.out.println("\n--- BUS COMPARISON ---");
        bus1.compareCapacity(bus2);

        // Create commuter objects
        Commuter commuter1 = new Commuter(101, "Daniel Smith", "CARD1001", 1500.0);
        Commuter commuter2 = new Commuter(102, "Emily Wilson", "CARD1002", 900.0);

        System.out.println("\n--- COMMUTERS ---");
        commuter1.displayInfo();
        commuter2.displayInfo();

        System.out.println("\n--- COMMUTER COMPARISON ---");
        commuter1.compareBalance(commuter2);

        // Demonstrate a method that changes an object's data
        System.out.println("\n--- ADDING CARD BALANCE ---");
        commuter2.addBalance(500.0);
        commuter2.displayInfo();

        // Create transport service objects
        TransportService service1 = new TransportService(1, "City Bus", "06:00-23:00", 100.0);
        TransportService service2 = new TransportService(2, "Express Bus", "07:00-22:00", 150.0);

        System.out.println("\n--- TRANSPORT SERVICES ---");
        service1.displayInfo();
        service2.displayInfo();

        System.out.println("\n--- SERVICE COMPARISON ---");
        service1.compareTicketPrice(service2);

        // Demonstrate getter and setter
        System.out.println("\n--- GETTER AND SETTER DEMONSTRATION ---");
        bus1.setDriverName("David Miller");
        System.out.println("Updated driver of Bus " + bus1.getBusId() + ": " + bus1.getDriverName());

        // Demonstrate validation in a setter
        System.out.println("\n--- VALIDATION DEMONSTRATION ---");
        bus2.setCapacity(-10);
        System.out.println("Capacity of Bus " + bus2.getBusId() + " is still " + bus2.getCapacity());

        System.out.println("\n=== PROGRAM FINISHED ===");
    }
}
