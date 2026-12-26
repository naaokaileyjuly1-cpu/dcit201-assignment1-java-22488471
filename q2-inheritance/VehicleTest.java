// Okantey Naa Okailey 22488471 Question 2: Inheritance
public class VehicleTest {
    public static void main(String[] args) {
        double distanceKm = 20.0;

        Vehicle[] fleet = new Vehicle[] {
            new Trotro("GW-9473-24", 15, 5.00, "Circle - Madina"),
            new Taxi("GR-3322-25", 10.00, true),
            new IntercityBus("AS-3310-23", 45, 60.00, "STC"),
            new VipBus("GT-9004-26", 32, 90.00, "OA Travel", true)
        };

        for (Vehicle vehicle : fleet) {
            double fare = vehicle.calculateFare(distanceKm);
            System.out.printf("%s | 20km Fare: GHS %.2f%n", vehicle.getDetails(), fare);
        }
    }
}
    
