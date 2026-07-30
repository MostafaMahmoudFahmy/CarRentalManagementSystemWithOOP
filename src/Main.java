import java.util.Scanner;

public class Main {

    // Constants
    public static final int MAX_CARS = 20;
    public static final int MAX_CUSTOMERS = 20;

    // Arrays
    static Car[] cars = new Car[MAX_CARS];
    static Customer[] customers = new Customer[MAX_CUSTOMERS];


    // Counters
    static int carIndex = 0;
    static int customerIndex = 0;

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        System.out.println("========================================");
        System.out.println("      WELCOME TO SPEEDWAY RENTALS");
        System.out.println("========================================");

        do {

            displayMenu();

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    addRegularCar();
                    break;

                case 2:
                    addLuxuryCar();
                    break;

                case 3:
                    addCustomer();
                    break;

                case 4:
                    displayAllCars();
                    break;

                case 5:
                    displayAvailableCars();
                    break;

                case 6:
                    rentCar();
                    break;

                case 7:
                    returnCar();
                    break;

                case 8:
                    searchCarById();
                    break;

                case 9:
                    searchCarByBrand();
                    break;

                case 10:
                    displayAllCustomers();
                    break;

                case 0:

                    System.out.println("******************************************");
                    System.out.println("Thank you for using SpeedWay Rentals!");
                    System.out.println("******************************************");

                    System.out.println("Total Cars: " + Car.getCarCount());
                    System.out.println("Total Customers: " + Customer.getCount());
                    System.out.println("Total Income: " + Car.getTotalIncome());


                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }


    public static void displayMenu() {

        System.out.println("\n========================================");
        System.out.println("        SPEEDWAY RENTALS SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Regular Car");
        System.out.println("2. Add Luxury Car");
        System.out.println("3. Add Customer");
        System.out.println("4. Display All Cars");
        System.out.println("5. Display Available Cars");
        System.out.println("6. Rent a Car");
        System.out.println("7. Return a Car");
        System.out.println("8. Search Car by ID");
        System.out.println("9. Search Car by Brand");
        System.out.println("10. Display All Customers");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }


    public static void addRegularCar() {

        // check if the array is full or not
        if (carIndex >= MAX_CARS) {
            System.out.println("Can not add more cars , becouse fleet is completly full");
            return;
        }

        System.out.print("Enter Car Id : ");
        int id = scanner.nextInt();
        for (int i = 0; i < carIndex; i++) {
            if (cars[i].getId() == id) {
                System.out.println("car id already exist");
                return;
            }
        }
        System.out.print("Enter Brand : ");
        String brand = scanner.next();
        System.out.print("Enter Model : ");
        String model = scanner.next();
        System.out.print("Enter Year :");
        int year = scanner.nextInt();
        System.out.print("Enter Price Per Day: ");
        double price = scanner.nextDouble();
        cars[carIndex] = new Car(id, brand, model, year, price);
        carIndex++;
        System.out.println("Regular Car added successfully with id : " + id);


    }

    public static void addLuxuryCar() {
        if (carIndex == MAX_CARS) {
            System.out.println("Cannot add more cars. Fleet is full.");
            return;
        }

        System.out.print("Enter Car ID: ");
        int id = scanner.nextInt();

        for (int i = 0; i < carIndex; i++) {
            if (cars[i].getId() == id) {
                System.out.println("Error: Car ID already exists.");
                return;
            }
        }


        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Enter Model: ");
        String model = scanner.nextLine();

        System.out.print("Enter Year: ");
        int year = scanner.nextInt();

        System.out.print("Enter Price Per Day: ");
        double price = scanner.nextDouble();

        System.out.print("Enter Insurance Fee: ");
        double insuranceFee = scanner.nextDouble();

        // Create Luxury Car
        cars[carIndex] = new LuxuryCar(id, brand, model, year, price, insuranceFee);
        carIndex++;

        System.out.println("Luxury car added successfully with id : " + id);
    }

    public static void addCustomer() {
        if (customerIndex == MAX_CUSTOMERS) {
            System.out.println("Cannot add more customers.");
            return;
        }
        System.out.print("Enter Customer ID: ");
        int id = scanner.nextInt();
        for (int i = 0; i < customerIndex; i++) {
            if (customers[i].getId() == id) {
                System.out.println("Error: Customer ID already exists.");
                return;
            }
        }

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();

        // Create Customer object
        customers[customerIndex] = new Customer(id, name, phone);
        customerIndex++;

        System.out.println("Customer added successfully.");
        System.out.println("Customer Name: " + name);
        System.out.println("Customer ID: " + id);
    }

    public static void displayAllCars() {
        if (carIndex == 0) {
            System.out.println("No cars in the fleet.");
            return;
        }

        System.out.println("========== All Cars ==========");

        for (int i = 0; i < carIndex; i++) {

            System.out.println("Car Number: " + (i + 1));
            cars[i].displayCar();
        }
        System.out.println("**********************************");
    }

    public static void displayAvailableCars() {

        if (carIndex == 0) {
            System.out.println("No Cars in the fleet");
            return;
        }

        System.out.println("All Available Cars");
        int count = 0;
        for (int i = 0; i < carIndex; i++) {
            if (cars[i].isAvailable()) {
                System.out.println("Car Number : " + (count + 1));
                cars[i].displayCar();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("There are no available cars.");
        } else {
            System.out.println("Total Available Cars: " + count);
        }

    }

    public static void rentCar() {

        System.out.print("Enter Customer ID :");
        int customerId = scanner.nextInt();
        System.out.print("Enter Car ID : ");
        int carId = scanner.nextInt();
        System.out.println("Enter Number of Days");
        int days = scanner.nextInt();


        Customer customer = null;
        Car car = null;
        //1. Find the customer; if not found, stop with an error.
        for (int i = 0; i < customerIndex; i++) {
            // find the customer
            if (customers[i].getId() == customerId) {
                customer = customers[i];
                break;
            }
            // customer not found
            if (customer == null) {
                System.out.println("Customer Not Fount");
                return;
            }
        }
//2. Check that the customer does not already hold a car.
        if (customer.getRentedCarId() != -1) {
            System.out.println("Customer has a rented car");
            return;
        }
        // 3. Find the car; if not found, stop with an error.
        for (int i = 0; i < carIndex; i++) {
            if (cars[i].getId() == carId) {
                car = cars[i];
                break;
            }
        }

        if (car == null) {
            System.out.println("Car Not Found");
            return;
        }
        //4. Check that the car is available.
        if (!car.isAvailable()) {
            System.out.println("This car is already rented.");
            return;
        }
        //5. Check that the number of days is greater than zero.
        if (days <= 0) {
            System.out.println("Number of rental days must be greater than zero.");
            return;
        }
        //6. If the car is a luxury car, check that the number of days is not less than the
        //minimum rental period.
        if (car instanceof LuxuryCar) {
            LuxuryCar luxuryCar = (LuxuryCar) car;
            if (days < luxuryCar.getMinimumRentalDays()) {
                System.out.println("Luxury cars must be rented for at least "
                        + luxuryCar.getMinimumRentalDays() + " days.");
                return;
            }
        }
//7. Calculate the cost
        double cost = car.getPricePerDay() * days;
        if (car instanceof LuxuryCar) {
            LuxuryCar luxuryCar = (LuxuryCar) car;
            cost += luxuryCar.getInsuranceFee();

        }
        cost = cost + (cost * Car.getTaxRate());

        // Update car information
        car.setAvailable(false);
        // Update customer information
        customer.setRentedCarId(car.getId());
        customer.setRentedDays(days);
        customer.setTatalPaid(customer.getTatalPaid() + cost);


        Car.addIncome(cost);

        // Print receipt
        System.out.println("\n========== Rental Receipt ==========");
        System.out.println("Customer Name : " + customer.getName());
        System.out.println("Car           : " + car.getBrand() + " " + car.getModel());
        System.out.println("Rental Days   : " + days);
        System.out.println("Final Cost    : " + cost);

    }

    public static void returnCar() {

        System.out.println("Enter the Customer Id");
        int customerId = scanner.nextInt();
        Customer customer = null;
        Car car = null;
        for (int i = 0; i < customerIndex; i++) {
            if (customers[i].getId() == customerId) {
                customer = customers[i];
                break;
            }
        }
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        if (customer.getRentedCarId() == -1) {
            System.out.println("This customer has no rented car.");
            return;
        }

        for (int i = 0; i < carIndex; i++) {
            if (cars[i].getId() == customer.getRentedCarId()) {
                car = cars[i];
                break;
            }
        }

        // return the car
        if (car != null) {
            car.setAvailable(true);
            customer.setRentedCarId(-1);
            customer.setRentedCarId(-1);
            customer.setRentedDays(0);
            System.out.println("Car returned successfully.");
            car.displayCar();
        } else {
            System.out.println("Car not found.");

        }


    }

    public static void searchCarById() {

        System.out.print("Enter Car id ");
        int carId = scanner.nextInt();
        for (int i = 0; i < carIndex; i++) {
            if (cars[i].getId() == carId) {
                System.out.println("Car Found");
                cars[i].displayCar();
                return;
            }
        }
        System.out.println("Car not found");
    }

    public static void searchCarByBrand() {
        System.out.print("Enter Car Brand : ");
        String carBrand = scanner.next();
        int count = 0;
        for (int i = 0; i < carIndex; i++) {
            if (cars[i].getBrand().equalsIgnoreCase(carBrand)) {
                System.out.println("Car " + (count + 1));
                cars[i].displayCar();
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No cars found with this brand.");
        } else {
            System.out.println("Total car found  = " + count);
        }
    }

    public static void displayAllCustomers() {

        if (customerIndex == 0) {
            System.out.println("No Customers");
            return;
        }
        for (int i = 0; i < customerIndex; i++) {
            Customer customer = customers[i];
            System.out.println("\nCustomer " + (i + 1));
            System.out.println("ID: " + customer.getId());
            System.out.println("Name: " + customer.getName());
            System.out.println("Phone: " + customer.getPhone());


            if (customer.getRentedCarId() == -1) {
                System.out.println("Current Car: None");
            } else {
                Car car = null;
                for (int j = 0; j < carIndex; j++) {
                    if (cars[j].getId() == customer.getRentedCarId()) {
                        car = cars[j];
                        break;
                    }
                }
                if (car != null) {
                    car.displayCar();
                } else {
                    System.out.println("Current Car: None");
                }
            }

            System.out.println("Total Paid: " + customer.getTatalPaid());

        }

    }
}