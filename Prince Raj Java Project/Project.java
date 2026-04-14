import java.util.Scanner;

class Doctor {
    private String doctorId, name, specialization;
    private String[] slots;

    public Doctor(String id, String name, String spec, String[] slots) {
        this.doctorId = id;
        this.name = name;
        this.specialization = spec;
        this.slots = slots;
    }

    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String[] getSlots() { return slots; }

    public boolean hasSlot(String slot) {
        for (String s : slots) {
            if (s.equalsIgnoreCase(slot)) return true;
        }
        return false;
    }
}

class Patient {
    private String patientId, name, ailment;
    private int age;

    public Patient(String id, String name, int age, String ailment) {
        this.patientId = id;
        this.name = name;
        this.age = age;
        this.ailment = ailment;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
}

class Appointment {
    private String appointmentId;
    private Doctor doctor;
    private Patient patient;
    private String slot;
    private boolean cancelled;

    public Appointment(String id, Doctor d, Patient p, String slot) {
        this.appointmentId = id;
        this.doctor = d;
        this.patient = p;
        this.slot = slot;
        this.cancelled = false;
    }

    public String getId() { return appointmentId; }
    public Doctor getDoctor() { return doctor; }
    public Patient getPatient() { return patient; }
    public String getSlot() { return slot; }
    public boolean isCancelled() { return cancelled; }

    public void cancel() {
        cancelled = true;
    }
}

class AppointmentManager {
    private Doctor[] doctors;
    private Patient[] patients;
    private Appointment[] appointments = new Appointment[100];
    private int count = 0;

    public AppointmentManager(Doctor[] d, Patient[] p) {
        this.doctors = d;
        this.patients = p;
    }

    public Doctor findDoctor(String id) {
        for (Doctor d : doctors)
            if (d.getDoctorId().equals(id)) return d;
        return null;
    }

    public Patient findPatient(String id) {
        for (Patient p : patients)
            if (p.getPatientId().equals(id)) return p;
        return null;
    }

    public boolean isSlotAvailable(Doctor doc, String slot) {
        for (int i = 0; i < count; i++) {
            Appointment a = appointments[i];
            if (!a.isCancelled() &&
                a.getDoctor().getDoctorId().equals(doc.getDoctorId()) &&
                a.getSlot().equalsIgnoreCase(slot)) {
                return false;
            }
        }
        return true;
    }

    public void bookAppointment(String apptId, String docId, String patId, String slot) {
        Doctor doc = findDoctor(docId);
        if (doc == null) {
            System.out.println("❌ Doctor not found");
            return;
        }

        if (!doc.hasSlot(slot)) {
            System.out.println("❌ Invalid slot");
            return;
        }

        if (!isSlotAvailable(doc, slot)) {
            System.out.println("❌ Slot already booked");
            return;
        }

        Patient pat = findPatient(patId);
        if (pat == null) {
            System.out.println("❌ Patient not found");
            return;
        }

        appointments[count++] = new Appointment(apptId, doc, pat, slot);
        System.out.println("✅ Appointment booked successfully!");
    }

    public void cancelAppointment(String id) {
        for (int i = 0; i < count; i++) {
            if (appointments[i].getId().equals(id)) {
                if (appointments[i].isCancelled()) {
                    System.out.println("⚠ Already cancelled");
                } else {
                    appointments[i].cancel();
                    System.out.println("✅ Cancelled successfully");
                }
                return;
            }
        }
        System.out.println("❌ Appointment not found");
    }

    public void showAppointments() {
        if (count == 0) {
            System.out.println("No appointments yet.");
            return;
        }

        for (int i = 0; i < count; i++) {
            Appointment a = appointments[i];
            String status = a.isCancelled() ? "CANCELLED" : "CONFIRMED";

            System.out.println("[" + status + "] " +
                    a.getId() + " | " +
                    a.getDoctor().getName() + " | " +
                    a.getPatient().getName() + " | " +
                    a.getSlot());
        }
    }

    public void showDoctors() {
        for (Doctor d : doctors) {
            System.out.println(d.getDoctorId() + " - " + d.getName() +
                    " (" + d.getSpecialization() + ")");
        }
    }

    public void showPatients() {
        for (Patient p : patients) {
            System.out.println(p.getPatientId() + " - " + p.getName());
        }
    }
}

public class Project {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] slots = {"09:00 AM", "10:00 AM", "11:00 AM"};

        Doctor[] doctors = {
                new Doctor("D1", "Dr. Sarah", "Cardiologist", slots),
                new Doctor("D2", "Dr. Raj", "Dentist", slots)
        };

        Patient[] patients = {
                new Patient("P1", "Alice", 25, "Fever"),
                new Patient("P2", "Bob", 30, "Tooth Pain")
        };

        AppointmentManager manager = new AppointmentManager(doctors, patients);

        while (true) {
            System.out.println("\n==== HOSPITAL SYSTEM ====");
            System.out.println("1. Show Doctors");
            System.out.println("2. Show Patients");
            System.out.println("3. Book Appointment");
            System.out.println("4. Cancel Appointment");
            System.out.println("5. View Appointments");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    manager.showDoctors();
                    break;

                case 2:
                    manager.showPatients();
                    break;

                case 3:
                    System.out.print("Enter Appointment ID: ");
                    String aid = sc.nextLine();
                    System.out.print("Enter Doctor ID: ");
                    String did = sc.nextLine();
                    System.out.print("Enter Patient ID: ");
                    String pid = sc.nextLine();
                    System.out.print("Enter Slot (e.g. 09:00 AM): ");
                    String slot = sc.nextLine();

                    manager.bookAppointment(aid, did, pid, slot);
                    break;

                case 4:
                    System.out.print("Enter Appointment ID: ");
                    String cid = sc.nextLine();
                    manager.cancelAppointment(cid);
                    break;

                case 5:
                    manager.showAppointments();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}