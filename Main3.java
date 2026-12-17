
class Vehicle {

    String registrationNumber;
    String brand;
    double rentPerDay;

    // Default Constructor
    Vehicle() {
        registrationNumber = "Not Assigned";
        brand = "Not Assigned";
        rentPerDay = 0;

        System.out.println("Vehicle Default Constructor");
    }

    // Parameterized Constructor
    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;

        System.out.println("Vehicle Parameterized Constructor");
    }

    // Copy Constructor
    Vehicle(Vehicle v) {
        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;

        System.out.println("Vehicle Copy Constructor");
    }
}

class Car extends Vehicle {

    int seats;
    boolean ac;

    // Default Constructor
    Car() {
        super();

        seats = 0;
        ac = false;

        System.out.println("Car Default Constructor");
    }

    // Parameterized Constructor
    Car(String registrationNumber, String brand,
        double rentPerDay, int seats, boolean ac) {

        super(registrationNumber, brand, rentPerDay);

        this.seats = seats;
        this.ac = ac;

        System.out.println("Car Parameterized Constructor");
    }

    // Copy Constructor
    Car(Car c) {
        super(c);

        this.seats = c.seats;
        this.ac = c.ac;

        System.out.println("Car Copy Constructor");
    }

    // Calculate Rent
    double calculateRent(int days) {

        double total = rentPerDay * days;

        if (ac == true) {
            total = total + (total * 0.10);
        }

        return total;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

class Main3 {

    public static void main(String[] args) {

        // 1. Fully specified car
        System.out.println("\n--- Fully Specified Car ---");

        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        c1.display();

        System.out.println("Rent for 3 days: " + c1.calculateRent(3));


        // 2. Placeholder car
        System.out.println("\n--- Placeholder Car ---");

        Car c2 = new Car();

        c2.display();


        // 3. Clone of existing car
        System.out.println("\n--- Cloned Car ---");

        Car c3 = new Car(c1);

        c3.display();

        System.out.println("Rent for 2 days: " + c3.calculateRent(2));
    }
}

