// Smartphone Composition Model using Composition in Java

// Screen class represents the smartphone display
class Screen {

    // Private attributes
    private double size;
    private String resolution;
    private String type;

    // Constructor
    public Screen(double size, String resolution, String type) {
        this.size = size;
        this.resolution = resolution;
        this.type = type;
    }

    // Method to display content
    public void display(String content) {
        System.out.println("Displaying on screen: " + content);
    }

    // Method to show screen information
    public void showScreenInfo() {
        System.out.println("Screen Size: " + size + " inches");
        System.out.println("Resolution: " + resolution);
        System.out.println("Screen Type: " + type);
    }
}

// Battery class represents smartphone battery
class Battery {

    // Private attributes
    private int capacity;
    private int percentage;

    // Constructor
    public Battery(int capacity, int percentage) {
        this.capacity = capacity;
        this.percentage = percentage;
    }

    // Method to charge battery
    public void charge(int amount) {
        percentage += amount;

        if (percentage > 100) {
            percentage = 100;
        }

        System.out.println("Battery charged to " + percentage + "%");
    }

    // Method to use battery
    public void use(int amount) {
        percentage -= amount;

        if (percentage < 0) {
            percentage = 0;
        }

        System.out.println("Battery remaining: " + percentage + "%");
    }

    // Method to show battery information
    public void showBatteryInfo() {
        System.out.println("Battery Capacity: " + capacity + " mAh");
        System.out.println("Battery Percentage: " + percentage + "%");
    }
}

// Processor class represents smartphone processor
class Processor {

    // Private attributes
    private String model;
    private int cores;
    private double clockSpeed;

    // Constructor
    public Processor(String model, int cores, double clockSpeed) {
        this.model = model;
        this.cores = cores;
        this.clockSpeed = clockSpeed;
    }

    // Method to process tasks
    public void process(String task) {
        System.out.println("Processor is processing: " + task);
    }

    // Method to show processor information
    public void showProcessorInfo() {
        System.out.println("Processor Model: " + model);
        System.out.println("Cores: " + cores);
        System.out.println("Clock Speed: " + clockSpeed + " GHz");
    }
}

// Camera class represents smartphone camera
class Camera {

    // Private attributes
    private String resolution;
    private String type;

    // Constructor
    public Camera(String resolution, String type) {
        this.resolution = resolution;
        this.type = type;
    }

    // Method to click picture
    public void clickPicture() {
        System.out.println(type + " Camera clicked a picture with resolution " + resolution);
    }

    // Method to show camera information
    public void showCameraInfo() {
        System.out.println("Camera Resolution: " + resolution);
        System.out.println("Camera Type: " + type);
    }
}

// Smartphone class uses composition
class Smartphone {

    // Composition objects
    private Screen screen;
    private Battery battery;
    private Processor processor;
    private Camera camera;

    // Constructor
    public Smartphone(Screen screen, Battery battery, Processor processor, Camera camera) {
        this.screen = screen;
        this.battery = battery;
        this.processor = processor;
        this.camera = camera;
    }

    // Method to start phone
    public void startPhone() {
        System.out.println("Smartphone is starting...");
        processor.process("Booting System");
        screen.display("Welcome to Smartphone");
    }

    // Method to use camera
    public void useCamera() {
        camera.clickPicture();
        battery.use(5);
    }

    // Method to watch video
    public void watchVideo() {
        screen.display("Playing Video...");
        processor.process("Video Rendering");
        battery.use(10);
    }

    // Method to charge phone
    public void chargePhone(int amount) {
        battery.charge(amount);
    }

    // Method to show smartphone details
    public void showPhoneDetails() {
        System.out.println("\n----- Smartphone Details -----");
        screen.showScreenInfo();
        battery.showBatteryInfo();
        processor.showProcessorInfo();
        camera.showCameraInfo();
    }
}

// Main class
 class SmartphoneCompositionModel {

    public static void main(String[] args) {

        // Creating component objects
        Screen screen = new Screen(6.5, "2400x1080", "AMOLED");
        Battery battery = new Battery(5000, 80);
        Processor processor = new Processor("Snapdragon 8 Gen 2", 8, 3.2);
        Camera camera = new Camera("64 MP", "Rear");

        // Creating Smartphone object using composition
        Smartphone phone = new Smartphone(screen, battery, processor, camera);

        // Demonstrating functionalities
        phone.startPhone();

        System.out.println();

        phone.useCamera();

        System.out.println();

        phone.watchVideo();

        System.out.println();

        phone.chargePhone(15);

        System.out.println();

        phone.showPhoneDetails();
    }
}