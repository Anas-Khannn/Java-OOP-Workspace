import java.util.ArrayList;
import java.util.Scanner;

// ── Doctor class ─────────────────────────────────────────────────────────────
class Doctor {
    private int id;
    private String name;
    private String specialty;
    private ArrayList<Patient> patients;   // Patients assigned to this doctor

    public Doctor(int id, String name, String specialty) {
        this.id        = id;
        this.name      = name;
        this.specialty = specialty;
        this.patients  = new ArrayList<>();
    }

    // Getters
    public int getId()            { return id; }
    public String getName()       { return name; }
    public String getSpecialty()  { return specialty; }
    public ArrayList<Patient> getPatients() { return patients; }

    // Add a patient to this doctor's list
    public void addPatient(Patient p)    { patients.add(p); }
    // Remove a patient from this doctor's list
    public void removePatient(Patient p) { patients.remove(p); }

    @Override
    public String toString() {
        return String.format("[ID:%03d] Dr. %-20s | Specialty: %-20s | Patients: %d",
                id, name, specialty, patients.size());
    }
}

// ── Patient class ─────────────────────────────────────────────────────────────
class Patient {
    private int id;
    private String name;
    private int age;
    private String disease;
    private Doctor assignedDoctor;   // Single doctor assignment only

    public Patient(int id, String name, int age, String disease) {
        this.id      = id;
        this.name    = name;
        this.age     = age;
        this.disease = disease;
        this.assignedDoctor = null;
    }

    // Getters & Setters
    public int getId()                   { return id; }
    public String getName()              { return name; }
    public int getAge()                  { return age; }
    public String getDisease()           { return disease; }
    public Doctor getAssignedDoctor()    { return assignedDoctor; }
    public void setAssignedDoctor(Doctor d) { this.assignedDoctor = d; }

    @Override
    public String toString() {
        String doc = (assignedDoctor != null) ? "Dr. " + assignedDoctor.getName() : "Unassigned";
        return String.format("[ID:%03d] %-15s | Age: %3d | Disease: %-20s | Doctor: %s",
                id, name, age, disease, doc);
    }
}

// ── Hospital Management System ─────────────────────────────────────────────────
public class HospitalManagementSystem {

    private ArrayList<Doctor>  doctors  = new ArrayList<>();
    private ArrayList<Patient> patients = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private int doctorIdCounter  = 1;
    private int patientIdCounter = 1;

    // ── Helper: Find Doctor by ID ──────────────────────────────────────────────
    private Doctor findDoctor(int id) {
        for (Doctor d : doctors) if (d.getId() == id) return d;
        return null;
    }

    // ── Helper: Find Patient by ID ─────────────────────────────────────────────
    private Patient findPatient(int id) {
        for (Patient p : patients) if (p.getId() == id) return p;
        return null;
    }

    // ── Method: Add a new doctor ───────────────────────────────────────────────
    public void addDoctor() {
        System.out.print("\nEnter doctor name      : ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter specialty        : ");
        String specialty = scanner.nextLine().trim();

        Doctor doctor = new Doctor(doctorIdCounter++, name, specialty);
        doctors.add(doctor);
        System.out.println("[✓] Doctor added: " + doctor);
    }

    // ── Method: Add a new patient and assign to a doctor ──────────────────────
    public void addPatient() {
        if (doctors.isEmpty()) {
            System.out.println("[!] No doctors available. Please add a doctor first.");
            return;
        }

        System.out.print("\nEnter patient name     : ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter patient age      : ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter disease/condition: ");
        String disease = scanner.nextLine().trim();

        // Show available doctors
        System.out.println("\nAvailable Doctors:");
        for (Doctor d : doctors) System.out.println("  " + d);

        System.out.print("Enter Doctor ID to assign: ");
        int docId = Integer.parseInt(scanner.nextLine().trim());
        Doctor doctor = findDoctor(docId);

        if (doctor == null) {
            System.out.println("[!] Doctor ID not found.");
            return;
        }

        Patient patient = new Patient(patientIdCounter++, name, age, disease);
        patient.setAssignedDoctor(doctor);
        doctor.addPatient(patient);
        patients.add(patient);

        System.out.println("[✓] Patient '" + name + "' assigned to Dr. " + doctor.getName());
    }

    // ── Method: Display all patients of a specific doctor ─────────────────────
    public void displayPatientsPerDoctor() {
        if (doctors.isEmpty()) {
            System.out.println("[!] No doctors in the system.");
            return;
        }
        System.out.print("\nEnter Doctor ID: ");
        int docId = Integer.parseInt(scanner.nextLine().trim());
        Doctor doctor = findDoctor(docId);

        if (doctor == null) {
            System.out.println("[!] Doctor not found.");
            return;
        }

        System.out.println("\n===== Patients of " + doctor.getName() + " =====");
        if (doctor.getPatients().isEmpty()) {
            System.out.println("  No patients assigned.");
        } else {
            for (Patient p : doctor.getPatients()) System.out.println("  " + p);
        }
    }

    // ── Method: Display all doctors with their patients ────────────────────────
    public void displayAllDoctorsWithPatients() {
        if (doctors.isEmpty()) {
            System.out.println("[!] No doctors in the system.");
            return;
        }
        System.out.println("\n===== All Doctors & Their Patients =====");
        for (Doctor d : doctors) {
            System.out.println("\n  " + d);
            if (d.getPatients().isEmpty()) {
                System.out.println("    -> No patients assigned.");
            } else {
                for (Patient p : d.getPatients()) {
                    System.out.println("    -> " + p);
                }
            }
        }
    }

    // ── Method: Remove a patient entirely ─────────────────────────────────────
    public void removePatient() {
        System.out.print("\nEnter Patient ID to remove: ");
        int pid = Integer.parseInt(scanner.nextLine().trim());
        Patient patient = findPatient(pid);

        if (patient == null) {
            System.out.println("[!] Patient not found.");
            return;
        }

        if (patient.getAssignedDoctor() != null) {
            patient.getAssignedDoctor().removePatient(patient);
        }
        patients.remove(patient);
        System.out.println("[✓] Patient '" + patient.getName() + "' removed.");
    }

    // ── Method: Transfer patient to another doctor ─────────────────────────────
    public void transferPatient() {
        System.out.print("\nEnter Patient ID to transfer: ");
        int pid = Integer.parseInt(scanner.nextLine().trim());
        Patient patient = findPatient(pid);

        if (patient == null) {
            System.out.println("[!] Patient not found.");
            return;
        }

        System.out.println("Current doctor: " +
                (patient.getAssignedDoctor() != null ? "Dr. " + patient.getAssignedDoctor().getName() : "None"));

        System.out.println("\nAvailable Doctors:");
        for (Doctor d : doctors) System.out.println("  " + d);

        System.out.print("Enter new Doctor ID: ");
        int newDocId = Integer.parseInt(scanner.nextLine().trim());
        Doctor newDoctor = findDoctor(newDocId);

        if (newDoctor == null) {
            System.out.println("[!] Doctor ID not found.");
            return;
        }

        // Remove from old doctor
        if (patient.getAssignedDoctor() != null) {
            patient.getAssignedDoctor().removePatient(patient);
        }

        // Assign to new doctor
        patient.setAssignedDoctor(newDoctor);
        newDoctor.addPatient(patient);

        System.out.println("[✓] Patient '" + patient.getName() +
                "' transferred to Dr. " + newDoctor.getName());
    }

    // ── Menu-Driven Main Loop ──────────────────────────────────────────────────
    public void run() {
        int choice;
        do {
            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║      ANAS   HOSPITAL MANAGEMENT          ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.println("║  1. Add Doctor                           ║");
            System.out.println("║  2. Add Patient (Assign to Doctor)       ║");
            System.out.println("║  3. Display Patients of a Doctor         ║");
            System.out.println("║  4. Display All Doctors with Patients    ║");
            System.out.println("║  5. Remove Patient                       ║");
            System.out.println("║  6. Transfer Patient to Another Doctor   ║");
            System.out.println("║  0. Exit                                 ║");
            System.out.println("╚══════════════════════════════════════════╝");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1: addDoctor();                    break;
                case 2: addPatient();                   break;
                case 3: displayPatientsPerDoctor();     break;
                case 4: displayAllDoctorsWithPatients(); break;
                case 5: removePatient();                break;
                case 6: transferPatient();              break;
                case 0: System.out.println("Exiting Hospital System... Goodbye!"); break;
                default: System.out.println("[!] Invalid option. Please try again.");
            }
        } while (choice != 0);
    }

    // ── Entry Point ───────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new HospitalManagementSystem().run();
    }
}
