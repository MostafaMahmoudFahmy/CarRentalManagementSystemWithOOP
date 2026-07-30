public class Car {
    private int id ;
    private String brand ;
    private String model ;
    private int year ;
    private double pricePerDay ;
    private boolean available ;
    private static int carCount = 0 ;
    private static final double taxRate = 0.14 ;

    private static double totalIncome = 0;

    public Car()
    {
        this(0,"","" , 0 ,0.0);
    }

    public Car(int id, String brand, String model, int year, double pricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        setPricePerDay(pricePerDay);
        this.available =true;
        carCount++;

    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public static int getCarCount() {
        return carCount;
    }

    public static double getTaxRate()
    {
        return taxRate;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setPricePerDay(double pricePerDay)
    {
        this.pricePerDay = pricePerDay;
    }
    public static void addIncome(double amount) {
        totalIncome += amount;
    }
    public static double getTotalIncome() {
        return totalIncome;
    }
    public void displayCar()
    {
        System.out.println("Car Id : " + getId());
        System.out.println("Brand  : " +getBrand() );
        System.out.println("Model  : " + getModel());
        System.out.println("year   : " +getYear());
        System.out.println("Available : " + (available ? "Yes its available" : "Not its Not Available Now"));
        System.out.println("Price Per Day : " +getPricePerDay() );

    }


}
