// Oduro Benedicta Asumaa | 22448981 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Accra - Madina"),
            new Taxi("GT-2222-25", 8.0, true),
            new IntercityBus("GB-3001-24", 45, 20.0, "Metro Express"),
            new VipBus("VP-4004-26", 36, 30.0, "Royal Coaches", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
        }
    }
}
