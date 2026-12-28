// David Ackom Hayford |22483130 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        System.out.println("=== Q2: Transport Fares Test (20 km Trip) ===");

        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GW-5678-23", 10.00, true),
            new IntercityBus("GE-9012-22", 45, 25.00, "STC"),
            new VipBus("GT-3456-24", 35, 30.00, "VIP Jeoun", true)
        };

        double tripDistance = 20.0;

        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", tripDistance, v.calculateFare(tripDistance));
        }
    }
}
