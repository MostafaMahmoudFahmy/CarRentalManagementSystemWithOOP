public class LuxuryCar extends Car{

    private double insuranceFee;
    private final int minimumRentalDays = 3;

    public LuxuryCar(int id, String brand, String model, int year, double pricePerDay, double insuranceFee) {
        super(id, brand, model, year, pricePerDay);
        this.insuranceFee = insuranceFee;
    }

    public double getInsuranceFee() {
        return insuranceFee;
    }

    public int getMinimumRentalDays() {
        return minimumRentalDays;
    }

    public void setInsuranceFee(double insuranceFee) {
        this.insuranceFee = insuranceFee;
    }

    @Override
    public void displayCar() {
        super.displayCar();
        System.out.println("Insurance Fee: " + insuranceFee);
        System.out.println("Minimum Rental Days: " + minimumRentalDays);

    }
}
