package main;

import model.Patient;
import model.Doctor;
import model.Appointment;
import service.PatientService;
import service.DoctorService;
import service.AppointmentService;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static PatientService patientService         = new PatientService();
    static DoctorService doctorService           = new DoctorService();
    static AppointmentService appointmentService = new AppointmentService();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("      HOSPITAL APPOINTMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Patient Login");
            System.out.println("2. Patient Register");
            System.out.println("3. Admin Login");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: patientLogin();   break;
                case 2: patientRegister(); break;
                case 3: adminLogin();     break;
                case 0:
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ── PATIENT REGISTER ──────────────────────────────────────────────────
    static void patientRegister() {
        System.out.println("\n--- Patient Registration ---");
        System.out.print("Full Name : "); String name  = sc.nextLine();
        System.out.print("Email     : "); String email = sc.nextLine();
        System.out.print("Password  : "); String pass  = sc.nextLine();
        System.out.print("Phone     : "); String phone = sc.nextLine();
        System.out.print("Age       : "); int age      = sc.nextInt(); sc.nextLine();
        System.out.print("Gender    : "); String gender = sc.nextLine();

        boolean success = patientService.registerPatient(name, email, pass, phone, age, gender);
        System.out.println(success ? "Registered successfully!" : " Registration failed!");
    }

    // ── PATIENT LOGIN ─────────────────────────────────────────────────────
    static void patientLogin() {
        System.out.println("\n--- Patient Login ---");
        System.out.print("Email    : "); String email = sc.nextLine();
        System.out.print("Password : "); String pass  = sc.nextLine();

        Patient p = patientService.loginPatient(email, pass);
        if (p == null) {
            System.out.println("Invalid credentials!");
            return;
        }
        System.out.println("Welcome, " + p.getFullName() + "!");
        patientMenu(p);
    }

    // ── PATIENT MENU ──────────────────────────────────────────────────────
    static void patientMenu(Patient p) {
        while (true) {
            System.out.println("\n--- Patient Menu ---");
            System.out.println("1. View All Doctors");
            System.out.println("2. Search Doctor by Specialization");
            System.out.println("3. Book Appointment");
            System.out.println("4. My Appointments");
            System.out.println("5. Cancel Appointment");
            System.out.println("0. Logout");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1: viewAllDoctors();                    break;
                case 2: searchBySpecialization();            break;
                case 3: bookAppointment(p.getPatientId());  break;
                case 4: viewMyAppointments(p.getPatientId()); break;
                case 5: cancelAppointment();                 break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // ── ADMIN LOGIN ───────────────────────────────────────────────────────
    static void adminLogin() {
        System.out.println("\n--- Admin Login ---");
        System.out.print("Username : "); String user = sc.nextLine();
        System.out.print("Password : "); String pass = sc.nextLine();

        if (user.equals("Ruby") && pass.equals("ruby@26")) {
            System.out.println("Welcome, Admin!");
            adminMenu();
        } else {
            System.out.println("Invalid admin credentials!");
        }
    }

    // ── ADMIN MENU ────────────────────────────────────────────────────────
    static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. Delete Doctor");
            System.out.println("3. View All Appointments");
            System.out.println("0. Logout");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1: addDoctor();           break;
                case 2: deleteDoctor();        break;
                case 3: viewAllAppointments(); break;
                case 0: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // ── HELPERS ───────────────────────────────────────────────────────────
    static void viewAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        System.out.println("\n--- Available Doctors ---");
        for (Doctor d : doctors) {
            System.out.println("ID: " + d.getDoctorId()
                + " | " + d.getFullName()
                + " | " + d.getSpecialization()
                + " | Available: " + d.getAvailableDays());
        }
    }

    static void searchBySpecialization() {
        System.out.print("Enter specialization: ");
        String spec = sc.nextLine();
        List<Doctor> doctors = doctorService.getDoctorsBySpecialization(spec);
        if (doctors.isEmpty()) {
            System.out.println("No doctors found for: " + spec);
            return;
        }
        for (Doctor d : doctors) {
            System.out.println("ID: " + d.getDoctorId()
                + " | " + d.getFullName()
                + " | Available: " + d.getAvailableDays());
        }
    }

    static void bookAppointment(int patientId) {
        viewAllDoctors();
        System.out.print("Enter Doctor ID : "); int doctorId = sc.nextInt(); sc.nextLine();
        System.out.print("Reason          : "); String reason = sc.nextLine();
        System.out.print("Date (dd/MM/yyyy): "); String dateStr = sc.nextLine();

        try {
            Date date = new SimpleDateFormat("dd/MM/yyyy").parse(dateStr);
            boolean success = appointmentService.bookAppointment(patientId, doctorId, date, reason);
            System.out.println(success ? "Appointment booked!" : "Booking failed!");
        } catch (Exception e) {
            System.out.println("Invalid date format!");
        }
    }

    static void viewMyAppointments(int patientId) {
        List<Appointment> list = appointmentService.getMyAppointments(patientId);
        if (list.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        System.out.println("\n--- My Appointments ---");
        for (Appointment a : list) {
            System.out.println("ID: " + a.getAppointmentId()
                + " | Doctor ID: " + a.getDoctorId()
                + " | Date: " + a.getAppointmentDate()
                + " | Status: " + a.getStatus()
                + " | Reason: " + a.getReason());
        }
    }

    static void cancelAppointment() {
        System.out.print("Enter Appointment ID to cancel: ");
        int id = sc.nextInt(); sc.nextLine();
        boolean success = appointmentService.cancelAppointment(id);
        System.out.println(success ? "Appointment cancelled!" : "Cancel failed!");
    }

    static void addDoctor() {
        System.out.println("\n--- Add Doctor ---");
        System.out.print("Full Name       : "); String name  = sc.nextLine();
        System.out.print("Specialization  : "); String spec  = sc.nextLine();
        System.out.print("Email           : "); String email = sc.nextLine();
        System.out.print("Phone           : "); String phone = sc.nextLine();
        System.out.print("Available Days  : "); String days  = sc.nextLine();

        boolean success = doctorService.addDoctor(name, spec, email, phone, days);
        System.out.println(success ? "Doctor added!" : "Failed to add doctor!");
    }

    static void deleteDoctor() {
        System.out.print("Enter Doctor ID to delete: ");
        int id = sc.nextInt(); sc.nextLine();
        boolean success = doctorService.deleteDoctor(id);
        System.out.println(success ? "Doctor deleted!" : "Failed to delete!");
    }

    static void viewAllAppointments() {
        List<Appointment> list = appointmentService.getAllAppointments();
        if (list.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        System.out.println("\n--- All Appointments ---");
        for (Appointment a : list) {
            System.out.println("ID: " + a.getAppointmentId()
                + " | Patient ID: " + a.getPatientId()
                + " | Doctor ID: " + a.getDoctorId()
                + " | Date: " + a.getAppointmentDate()
                + " | Status: " + a.getStatus());
        }
    }
}