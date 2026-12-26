// Name: Elizabeth Dogbey | Student ID: 22457097 | Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Vehicle("GR-1234-24", 15, 5.0),
                new Trotro("GT-2345-23", 15, 3.0, "Madina - Accra"),
                new Taxi("GW-3456-22", 10.0, true),
                new IntercityBus("AS-4567-24", 45, 20.0, "STC"),
                new VipBus("GE-5678-25", 30, 20.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}