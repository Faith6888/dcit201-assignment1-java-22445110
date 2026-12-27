//Student Name - Faith Haruna
//Student ID - 22445110
//Question 2
public class VehicleTest {
    public static void main(String[] args){
        Trotro tr1 = new Trotro("GR-1234-56", 5, 10.0, "Spintex - Accra Mall");
        Taxi tx1 = new Taxi("GT-5678-90", 15.0, true);
        IntercityBus ib1 = new IntercityBus("AS-2468-10", 60, 20.0, "STC");
        VipBus vb1 = new VipBus("GW-6932-89", 15, 30.0, "VIP LT", true);

        Vehicle[] vehicles = {tr1, tx1, ib1, vb1};

        for(Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.println("The fare for 20km is GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
    
}
