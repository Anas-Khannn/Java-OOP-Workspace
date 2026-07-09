
// Base class
class Vehicle {
    protected String make;
    protected String model;
    protected int year;

    // Constructor 1: Default
    public Vehicle() {
        this("Unknown", "Unknown", 0);  // Constructor chaining
    }

    // Constructor 2: Make and Model only
    public Vehicle(String make, String model) {
        this(make, model, 2024);        // Constructor chaining
    }

    // Constructor 3: Full details
    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public void display() {
        System.out.println("Make  : " + make);
        System.out.println("Model : " + model);
        System.out.println("Year  : " + year);
    }
}

// Subclass Car
class Car extends Vehicle {
    private int seatingCapacity;

    // Constructor 1: Full details
    public Car(String make, String model, int year, int seatingCapacity) {
        super(make, model, year);       // super keyword to init inherited fields
        this.seatingCapacity = seatingCapacity;
    }

    // Constructor 2: Default year
    public Car(String make, String model, int seatingCapacity) {
        super(make, model);             // chains to Vehicle(make, model) -> year=2024
        this.seatingCapacity = seatingCapacity;
    }

    @Override
    public void display() {
        System.out.println("----- Car Details -----");
        super.display();                // reuse parent display
        System.out.println("Seating Capacity : " + seatingCapacity + " persons");
        System.out.println();
    }
}

// Subclass Truck
class Truck extends Vehicle {
    private double loadCapacityTons;

    // Constructor 1: Full details
    public Truck(String make, String model, int year, double loadCapacityTons) {
        super(make, model, year);
        this.loadCapacityTons = loadCapacityTons;
    }

    // Constructor 2: Default year
    public Truck(String make, String model, double loadCapacityTons) {
        super(make, model);
        this.loadCapacityTons = loadCapacityTons;
    }

    @Override
    public void display() {
        System.out.println("----- Truck Details -----");
        super.display();
        System.out.println("Load Capacity : " + loadCapacityTons + " tons");
        System.out.println();
    }
}

// Main class
 class VehicleRegistrationSystem {
    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   Vehicle Registration System          ");
        System.out.println("========================================\n");

        // --- Car Objects ---
        Car car1 = new Car("Toyota", "Corolla", 2022, 5);
        Car car2 = new Car("Honda", "Civic", 4);   // uses default year (2024)

        car1.display();
        car2.display();

        // --- Truck Objects ---
        Truck truck1 = new Truck("Hino", "700 Series", 2020, 15.5);
        Truck truck2 = new Truck("Isuzu", "ELF", 7.0);  // uses default year (2024)

        truck1.display();
        truck2.display();

        System.out.println("========================================");
        System.out.println("   Registration Complete                ");
        System.out.println("========================================");
    }
}
