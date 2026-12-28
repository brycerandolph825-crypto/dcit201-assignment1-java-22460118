//Agyeman Randolph Kwesi
//22460118
//question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 3.00, "Madina - Legon"),
                new Taxi("GT-5678-23", 10.00, true),
                new IntercityBus("AS-4321-22", 50, 20.00, "STC"),
                new VipBus("GW-8765-25", 30, 30.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}
