import java.math.BigDecimal;
import java.time.LocalDateTime;

class Patient {
    private final String patientId;
    private final String name;
    private final int age;

    Patient(String patientId, String name, int age) {
        if (patientId == null || patientId.isBlank() ||
            name == null || name.isBlank() || age < 0 || age > 120) {
            throw new IllegalArgumentException("Invalid patient details");
        }
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    Patient(String patientId, String name) {
        this(patientId, name, 0);
    }

    String getPatientId() { return patientId; }
    String getName() { return name; }
    int getAge() { return age; }
}

class Doctor {
    private final String doctorId;
    private final String name;
    private final String specialisation;
    private final BigDecimal fee;

    Doctor(String doctorId, String name, String specialisation, BigDecimal fee) {
        if (doctorId == null || doctorId.isBlank() || fee == null || fee.signum() < 0) {
            throw new IllegalArgumentException("Invalid doctor details");
        }
        this.doctorId = doctorId;
        this.name = name;
        this.specialisation = specialisation;
        this.fee = fee;
    }

    BigDecimal getFee() { return fee; }
    String getName() { return name; }
}

class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime dateTime;

    Appointment(Patient patient, Doctor doctor, LocalDateTime dateTime) {
        if (patient == null || doctor == null || dateTime == null) {
            throw new IllegalArgumentException("Appointment data required");
        }
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
    }

    void display() {
        System.out.println(patient.getName() + " with " + doctor.getName() + " at " + dateTime);
    }
}

class Bill {
    private final Patient patient;
    private final BigDecimal amount;
    private boolean paid;

    Bill(Patient patient, BigDecimal amount) {
        if (patient == null || amount == null || amount.signum() < 0) {
            throw new IllegalArgumentException("Invalid bill");
        }
        this.patient = patient;
        this.amount = amount;
        this.paid = false;
    }

    void markPaid() { paid = true; }
    void display() {
        System.out.println("Bill for " + patient.getName() + ": Rs. " + amount +
                           " | Paid: " + paid);
    }
}

public class Q4Demo {
    public static void main(String[] args) {
        Patient patient = new Patient("P001", "Arun", 68);
        Doctor doctor = new Doctor("D101", "Dr. Meena", "General Medicine",
                                   new BigDecimal("500.00"));
        Appointment appointment = new Appointment(patient, doctor,
                                   LocalDateTime.of(2026, 12, 24, 10, 0));
        Bill bill = new Bill(patient, doctor.getFee());

        appointment.display();
        bill.markPaid();
        bill.display();
    }
}
