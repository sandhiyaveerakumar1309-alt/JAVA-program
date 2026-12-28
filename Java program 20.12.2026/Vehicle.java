class Vehicle {
    String regNo;
    String type;
    static int count = 0;

    Vehicle(String regNo, String type) {
        this.regNo = regNo;
        this.type = type;
        count++;
    }

    void display() {
        System.out.println("Registration No: " + regNo);
        System.out.println("Vehicle Type: " + type);
    }

    static boolean compare(Vehicle v1, Vehicle v2) {
        return v1.type.equals(v2.type);
    }

    static void totalVehicles() {
        System.out.println("Total Vehicles: " + count);
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01", "Car");
        Vehicle v2 = new Vehicle("TN02", "Bike");
        Vehicle v3 = new Vehicle("TN03", "Car");

        v1.display();
        v2.display();
        v3.display();

        totalVehicles();

        System.out.println("Same Category: " + compare(v1, v3));
    }
}