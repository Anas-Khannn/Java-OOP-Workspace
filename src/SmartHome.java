import java.util.Scanner;


public class SmartHome {
    private String homeName;
    private Light[] homeLights;

    // Interface used for Anonymous Inner Class deployment
    interface RemoteController {
        void executeOverride();
    }

    /**
     * Outer Class Constructor - Initializes the foundational architecture
     */
    public SmartHome(String homeName) {
        this.homeName = homeName;
        // Instantiating Member Inner Classes inside pre-allocated storage array
        this.homeLights = new Light[] {
                new Light("Living Room"),
                new Light("Master Bedroom"),
                new Light("Kitchen")
        };
    }

    // ========================================================================
    // 1. MEMBER INNER CLASS DEFINITION
    // ========================================================================
    public class Light {
        private String roomName;
        private boolean status; // true = ON, false = OFF

        public Light(String roomName) {
            this.roomName = roomName;
            this.status = false; // Default state is off
        }

        public void turnOn() {
            this.status = true;
            System.out.println(" >> [SUCCESS] " + roomName + " Light has been powered ON.");
        }

        public void turnOff() {
            this.status = false;
            System.out.println(" >> [SUCCESS] " + roomName + " Light has been powered OFF.");
        }

        public String getStatus() {
            return this.status ? "ON" : "OFF";
        }

        public String getRoomName() {
            return this.roomName;
        }
    }

    // ========================================================================
    // 2. STATIC NESTED CLASS DEFINITION
    // ========================================================================
    public static class Thermostat {
        private int currentTemperature;

        public Thermostat() {
            this.currentTemperature = 22; // Default baseline temperature (Celsius)
        }

        public void setTemperature(int temp) {
            if (temp >= 16 && temp <= 30) {
                this.currentTemperature = temp;
                System.out.println(" >> [SUCCESS] Thermostat set to " + temp + "°C.");
            } else {
                System.out.println(" >> [ERROR] Invalid bounds! Maintain safe range (16°C - 30°C).");
            }
        }

        public int getTemperature() {
            return this.currentTemperature;
        }
    }

    // ========================================================================
    // 3. LOCAL INNER CLASS METHOD IMPLEMENTATION
    // ========================================================================
    public void manageSecurity(int securityActionChoice) {
        // Enforcing local constraints - variable acts as effectively final
        final String operationalZone = "Central Residential Perimeter";

        // Local Inner Class definition inside the execution block
        class Security {
            private boolean isArmed = false;

            public void arm() {
                this.isArmed = true;
                System.out.println(" -> INITIALIZING PERIMETER SCANS...");
                System.out.println(" >> [SECURE] Security System ARMED for zone: " + operationalZone);
            }

            public void disarm() {
                this.isArmed = false;
                System.out.println(" -> DEACTIVATING MOTION SENSORS...");
                System.out.println(" >> [WARNING] Security System DISARMED for zone: " + operationalZone);
            }
        }

        // Instantiating and executing the local inner class directly inside the method context
        Security monitor = new Security();
        if (securityActionChoice == 1) {
            monitor.arm();
        } else if (securityActionChoice == 2) {
            monitor.disarm();
        } else {
            System.out.println(" >> [ERROR] Invalid transaction inside security sub-routine.");
        }
    }

    // ========================================================================
    // 4. ANONYMOUS INNER CLASS METHOD IMPLEMENTATION
    // ========================================================================
    public void triggerRemoteAccess() {
        System.out.println(" -> Attempting secure remote linkage with external gateway...");

        // Dynamic construction of an Anonymous Inner Class extending RemoteController interface
        RemoteController proxyGateway = new RemoteController() {
            private final String authorizationToken = "AUTH-TOKEN-AES-99X71";

            @Override
            public void executeOverride() {
                System.out.println(" >> [LINK ESTABLISHED] Remote access authorized successfully.");
                System.out.println(" >> [LOG] Admin Token verified: " + authorizationToken);
                System.out.println(" >> [OVERRIDE] Global Diagnostics complete. All systems nominal.");
            }
        };

        // Fire the overridden behavior
        proxyGateway.executeOverride();
    }

    // Helper getter for the lights array
    public Light[] getHomeLights() {
        return this.homeLights;
    }

    public String getHomeName() {
        return this.homeName;
    }

    // ========================================================================
    // MAIN INTERACTIVE APPLICATION DRIVER
    // ========================================================================
    public static void main(String[] args) {
        Scanner consoleReader = new Scanner(System.in);

        System.out.println("====================================================================");
        System.out.println("     WELCOME TO THE SMART HOME AUTOMATION ENVIRONMENT ENGINE        ");
        System.out.println("   Developed by: ANAS KHAN | Department of Computer Science, UET    ");
        System.out.println("====================================================================");

        SmartHome myAutomationCore = new SmartHome("UET Automated Elite Hub");
        // Instantiate the Static Nested Class component independently
        SmartHome.Thermostat coreThermostat = new SmartHome.Thermostat();

        boolean processingActive = true;

        while (processingActive) {
            System.out.println("\n+--------------------------------------------------+");
            System.out.println("|         CENTRAL CONTROL GATEWAY INTERFACE        |");
            System.out.println("+--------------------------------------------------+");
            System.out.println("| 1. Control Environmental Lights (Member Inner)   |");
            System.out.println("| 2. Manage Climate Thermostat    (Static Nested)  |");
            System.out.println("| 3. Configure Security Perimeter  (Local Inner)   |");
            System.out.println("| 4. Request Cloud Remote Access   (Anonymous Inner)|");
            System.out.println("| 5. Safely Shut Down Automation System            |");
            System.out.println("+--------------------------------------------------+");
            System.out.print("Select target operational sub-system (1-5): ");

            if (!consoleReader.hasNextInt()) {
                System.out.println(" >> [ERROR] Invalid syntax! Enter numeric digits only.");
                consoleReader.next(); // Flush buffer garbage
                continue;
            }

            int selectionMenuChoice = consoleReader.nextInt();

            switch (selectionMenuChoice) {
                case 1:
                    // Interactive management of Member Inner Class components
                    System.out.println("\n--- LIGHTS MANAGEMENT SUB-CONSOLE ---");
                    SmartHome.Light[] targetLights = myAutomationCore.getHomeLights();
                    for (int i = 0; i < targetLights.length; i++) {
                        System.out.println("[" + i + "] " + targetLights[i].getRoomName() + " | Status: " + targetLights[i].getStatus());
                    }
                    System.out.print("Select room index to modify: ");
                    int roomSelectionIndex = consoleReader.nextInt();

                    if (roomSelectionIndex >= 0 && roomSelectionIndex < targetLights.length) {
                        System.out.print("Choose execution parameter (1 = Turn ON, 2 = Turn OFF): ");
                        int actionIndex = consoleReader.nextInt();
                        if (actionIndex == 1) {
                            targetLights[roomSelectionIndex].turnOn();
                        } else if (actionIndex == 2) {
                            targetLights[roomSelectionIndex].turnOff();
                        } else {
                            System.out.println(" >> [ERROR] Out of bounds action argument.");
                        }
                    } else {
                        System.out.println(" >> [ERROR] Requested room does not exist.");
                    }
                    break;

                case 2:
                    // Management of Static Nested Class component
                    System.out.println("\n--- CLIMATE THERMOSTAT CONTROL SYSTEM ---");
                    System.out.println("Current registered environment status: " + coreThermostat.getTemperature() + "°C");
                    System.out.print("Enter target temperature change (16 - 30 Celsius): ");
                    int intendedTemperature = consoleReader.nextInt();
                    coreThermostat.setTemperature(intendedTemperature);
                    break;

                case 3:
                    // Triggering Local Inner Class architecture through method execution
                    System.out.println("\n--- EXECUTIVE PROTECTION SYSTEM ---");
                    System.out.println("1. ARM Central Security Infrastructure");
                    System.out.println("2. DISARM Active Perimeter Defense");
                    System.out.print("Select operational toggle state (1-2): ");
                    int securityToggleChoice = consoleReader.nextInt();
                    myAutomationCore.manageSecurity(securityToggleChoice);
                    break;

                case 4:
                    // Invoking Anonymous Inner Class mechanics dynamically
                    System.out.println("\n--- DISTRIBUTED CLOUD REMOTE OVERRIDE MODULE ---");
                    myAutomationCore.triggerRemoteAccess();
                    break;

                case 5:
                    // Graceful termination routine
                    System.out.println("\n====================================================================");
                    System.out.println(" >> TERMINATING AUTOMATION RUNTIME CORES VIA USER REQUEST...");
                    System.out.println("    [CLEANUP] Closing IO streams and database interfaces.");
                    System.out.println("    SYSTEM SECURE. Goodbye, Administrator Anas Khan.");
                    System.out.println("====================================================================");
                    processingActive = false;
                    break;

                default:
                    System.out.println(" >> [ERROR] Undefined operational flag. Try integers within 1-5.");
            }
        }
        consoleReader.close();
    }
}
