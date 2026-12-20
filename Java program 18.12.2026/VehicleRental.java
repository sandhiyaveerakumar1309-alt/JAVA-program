

class Vehicle {
    String regNo;
    String brand;
    double rent;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle Default Constructor");
        regNo = "Not Available";
        brand = "Not Available";
        rent = 0;
    }

    // Parameterized constructor
    Vehicle(String regNo, String brand, double rent) {
        System.out.println("Vehicle Parameterized Constructor");
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        System.out.println("Vehicle Copy Constructor");
        regNo = v.regNo;
        brand = v.brand;
        rent = v.rent;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    // Default constructor
    Car() {
        super();
        System.out.println("Car Default Constructor");
        seats = 0;
        ac = false;
    }

    // Parameterized constructor
    Car(String regNo, String brand, double rent,
        int seats, boolean ac) {

        super(regNo, brand, rent);
        System.out.println("Car Parameterized Constructor");

        this.seats = seats;
        this.ac = ac;
    }

    // Copy constructor
    Car(Car c) {
        super(c);
        System.out.println("Car Copy Constructor");

        seats = c.seats;
        ac = c.ac;
    }

    // Calculate rent
    void calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total = total + (total * 10 / 100);
        }

        System.out.println("Total Rent: " + total);
    }

    void display() {
        System.out.println("Registration Number: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rent);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

class VehicleRental{
    public static void main(String[] args) {

        // Fully specified object
        System.out.println("Full Details:");
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);
        c1.display();
        c1.calculateRent(3);

        // Placeholder object
        System.out.println("\nPlaceholder Object:");
        Car c2 = new Car();
        c2.display();

        // Clone object
        System.out.println("\nCopied Object:");
        Car c3 = new Car(c1);
        c3.display();
        c3.calculateRent(2);
    }
}

