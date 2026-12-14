// Name: Yeboah Vincent | ID: 22445210 | Question: 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Achimota"),
            new Taxi("GW-4321-23", 10.0, true),
            new IntercityBus("GT-9876-22", 45, 25.0, "STC"),
            new VipBus("GR-5555-24", 30, 30.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.1f km: GHS %.2f%n%n", distanceKm, v.calculateFare(distanceKm));
        }
    }
}