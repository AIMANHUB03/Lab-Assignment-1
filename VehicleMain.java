public class VehicleMain 
{
    public static void main(String[] args) 
    {
        Vehicle v1 = new Vehicle();
        v1.setDailyRate(100.00);

        Vehicle v2 = new Vehicle();

        v1.displayInfo();
        System.out.println("\n");
        v2.displayInfo();
        System.out.println("\n");

        System.out.println(v2.calculateRentalFee(5));
        System.out.println(v2.calculateRentalFee(5, 10));
        

        
    }
}
