public class Vehicle 
{
    private String plateNumber;
    private String brand;
    private double dailyRate;

    public Vehicle() 
    {
        this.plateNumber = "UNKNOWN";
        this.brand = "Generic";
        this.dailyRate = 0.0;
    }

    public Vehicle(String plateNumber, String brand, double dailyRate) 
    {
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.dailyRate = dailyRate;
    }

    public double getDailyRate() 
    {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) 
    {
        this.dailyRate = dailyRate;
    }

    public double calculateRentalFee(int days) 
    {
        return dailyRate * days;
    }

    public double calculateRentalFee(int days, double discountPercent) {
        double totalFee = (dailyRate * days) * (1 - (discountPercent / 100.0));
        return totalFee;
    }

    // Display Method
    public void displayInfo() {
        System.out.println("Plate Number: " + plateNumber);
        System.out.println("Brand: " + brand);
        System.out.printf("Daily Rate: RM " + dailyRate);
    }
}