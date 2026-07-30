public class Customer {
    private int id ;
    private String name ;
    private String phone;
    private int rentedCarId ;
    private int rentedDays;
    private double tatalPaid;

    private static int count = 0;

    public Customer()
    {
        this(0,"","");
    }

    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
//        this.rentedCarId = -1;
//        this.rentedDays = 0;
//        this.tatalPaid = 0.0;

        setRentedCarId(-1);
        setRentedDays(0);
        setTatalPaid(0.0);
        count++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public int getRentedCarId() {
        return rentedCarId;
    }

    public int getRentedDays() {
        return rentedDays;
    }

    public double getTatalPaid() {
        return tatalPaid;
    }

    public static int getCount() {
        return count;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public void setTatalPaid(double tatalPaid) {
        this.tatalPaid = tatalPaid;
    }

    public void setRentedDays(int rentedDays) {
        this.rentedDays = rentedDays;
    }

    public void setRentedCarId(int rentedCarId) {
        this.rentedCarId = rentedCarId;
    }


    public void displayCustomer() {
        System.out.println("Customer ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);

        if (rentedCarId == -1) {
            System.out.println("Rented Car is Non");
        } else {
            System.out.println("Rented Car ID: " + rentedCarId);
            System.out.println("Rented Days: " + rentedDays);
        }

        System.out.println("Total Paid: " + tatalPaid);
    }


}
