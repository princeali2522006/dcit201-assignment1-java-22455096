
/*
 * Name: Ahmed Sabit Ali
 * Student ID: 22455096
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        // Create the four different vehicles
        Trotro trotro = new Trotro("GR-1234-24", 15, 5.0, "Madina - Legon");

        Taxi taxi = new Taxi("GW-5678-25", 10.0, true);

        IntercityBus bus = new IntercityBus(
                "GT-9012-24", 50, 20.0, "VIP Jeoun");

        VipBus vipBus = new VipBus(
                "GS-3456-25", 40, 30.0, "STC", true);

        // Store all vehicles in one parent-class array
        Vehicle[] vehicles = { trotro, taxi, bus, vipBus };

        // Display details and calculate fare for 20 kilometres
        for (Vehicle vehicle : vehicles) {

            System.out.println(vehicle.getDetails());

            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));

            System.out.println("--------------------------------");
        }
    }
}
