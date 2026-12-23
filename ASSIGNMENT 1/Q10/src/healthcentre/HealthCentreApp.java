package healthcentre;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.*;

enum Category { WALK_IN, APPOINTMENT, SENIOR, EMERGENCY }
enum PaymentStatus { UNPAID, PAID }
enum ConsultationMode { IN_PERSON, TELE }

interface FeePolicy {
    BigDecimal calculate(BigDecimal baseFee, boolean eligible);
}

class StandardFeePolicy implements FeePolicy {
    public BigDecimal calculate(BigDecimal fee, boolean eligible) {
        return fee.setScale(2, RoundingMode.HALF_UP);
    }
}

class SubsidisedFeePolicy implements FeePolicy {
    public BigDecimal calculate(BigDecimal fee, boolean eligible) {
        BigDecimal discount = eligible
            ? fee.multiply(new BigDecimal("0.20")) : BigDecimal.ZERO;
        return fee.subtract(discount).setScale(2, RoundingMode.HALF_UP);
    }
}

class Patient {
    private final String id;
    private final String name;
    private final int age;
    private final Category category;
    private final long token;

    Patient(String id, String name, int age, Category category, long token) {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("ID and name are required");
        if (age < 0 || age > 120)
            throw new IllegalArgumentException("Invalid age");
        if (category == null)
            throw new IllegalArgumentException("Category is required");
        this.id = id;
        this.name = name;
        this.age = age;
        this.category = category;
        this.token = token;
    }

    String getId() { return id; }
    String getName() { return name; }
    int getAge() { return age; }
    Category getCategory() { return category; }
    long getToken() { return token; }

    int priority() {
        if (category == Category.EMERGENCY) return 3;
        if (category == Category.SENIOR) return 2;
        if (category == Category.APPOINTMENT) return 2;
        return 1;
    }
}

class Doctor {
    private final String id;
    private final String name;
    private final String speciality;
    private final BigDecimal fee;
    private final Set<LocalDateTime> booked = new HashSet<>();

    Doctor(String id, String name, String speciality, BigDecimal fee) {
        if (id == null || id.isBlank() || name == null || name.isBlank() ||
            fee == null || fee.signum() < 0)
            throw new IllegalArgumentException("Invalid doctor details or fee");
        this.id = id;
        this.name = name;
        this.speciality = speciality;
        this.fee = fee;
    }

    boolean book(LocalDateTime time) {
        if (time == null || time.isBefore(LocalDateTime.now())) return false;
        return booked.add(time);
    }

    BigDecimal getFee() { return fee; }
    String getName() { return name; }
    String getId() { return id; }
}

class Appointment {
    final Patient patient;
    final Doctor doctor;
    final LocalDateTime time;
    final ConsultationMode mode;

    Appointment(Patient patient, Doctor doctor, LocalDateTime time, ConsultationMode mode) {
        if (patient == null || doctor == null || time == null || mode == null)
            throw new IllegalArgumentException("Appointment details are required");
        this.patient = patient;
        this.doctor = doctor;
        this.time = time;
        this.mode = mode;
    }
}

class Bill {
    final String patientId;
    final BigDecimal baseFee;
    final BigDecimal total;
    PaymentStatus status;

    Bill(Patient patient, BigDecimal fee, boolean subsidyEligible, FeePolicy policy) {
        if (patient == null || fee == null || fee.signum() < 0 || policy == null)
            throw new IllegalArgumentException("Invalid bill details");
        patientId = patient.getId();
        baseFee = fee.setScale(2, RoundingMode.HALF_UP);
        total = policy.calculate(baseFee, subsidyEligible);
        status = PaymentStatus.UNPAID;
    }

    void pay() { status = PaymentStatus.PAID; }
}

class HealthCentre {
    private long nextToken = 1;
    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Patient> queue = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final List<Bill> bills = new ArrayList<>();

    void addDoctor(Doctor doctor) { doctors.add(doctor); }

    Patient register(String id, String name, int age, Category category) {
        if (patients.containsKey(id))
            throw new IllegalArgumentException("Duplicate patient ID");
        Patient patient = new Patient(id, name, age, category, nextToken++);
        patients.put(id, patient);
        queue.add(patient);
        return patient;
    }

    boolean bookAppointment(String patientId, String doctorId,
                            LocalDateTime time, ConsultationMode mode) {
        Patient patient = patients.get(patientId);
        Doctor doctor = null;
        for (Doctor candidate : doctors) {
            if (candidate.getId().equals(doctorId)) {
                doctor = candidate;
                break;
            }
        }
        if (patient == null || doctor == null) return false;
        if (!doctor.book(time)) return false;
        appointments.add(new Appointment(patient, doctor, time, mode));
        return true;
    }

    Patient nextPatient() {
        if (queue.isEmpty()) return null;
        queue.sort((a, b) -> {
            int result = Integer.compare(b.priority(), a.priority());
            return result != 0 ? result : Long.compare(a.getToken(), b.getToken());
        });
        return queue.remove(0);
    }

    Bill generateBill(Patient patient, Doctor doctor,
                      boolean subsidyEligible, FeePolicy policy) {
        Bill bill = new Bill(patient, doctor.getFee(), subsidyEligible, policy);
        bills.add(bill);
        return bill;
    }

    void dailySummary() {
        BigDecimal revenue = BigDecimal.ZERO;
        for (Bill bill : bills) {
            if (bill.status == PaymentStatus.PAID) revenue = revenue.add(bill.total);
        }
        System.out.println("Registered patients: " + patients.size());
        System.out.println("Appointments: " + appointments.size());
        System.out.println("Patients waiting: " + queue.size());
        System.out.println("Bills generated: " + bills.size());
        System.out.println("Paid revenue: Rs. " + revenue.setScale(2, RoundingMode.HALF_UP));
    }
}

public class HealthCentreApp {
    public static void main(String[] args) {
        HealthCentre centre = new HealthCentre();
        Doctor doctor = new Doctor("D101", "Dr. Meena", "General Medicine",
                                   new BigDecimal("500.00"));
        centre.addDoctor(doctor);

        Patient senior = centre.register("P001", "Arun", 68, Category.SENIOR);
        centre.register("P002", "Bala", 35, Category.WALK_IN);
        centre.register("P003", "Chitra", 42, Category.EMERGENCY);

        LocalDateTime slot = LocalDateTime.now().plusDays(1)
            .withHour(10).withMinute(0).withSecond(0).withNano(0);

        System.out.println("Appointment booked: " +
            centre.bookAppointment("P001", "D101", slot, ConsultationMode.TELE));
        System.out.println("Duplicate slot accepted: " +
            centre.bookAppointment("P002", "D101", slot, ConsultationMode.IN_PERSON));

        Patient next;
        while ((next = centre.nextPatient()) != null) {
            System.out.println("Next patient: " + next.getName() +
                               " | token " + next.getToken());
        }

        FeePolicy policy = new SubsidisedFeePolicy();
        Bill bill = centre.generateBill(senior, doctor, true, policy);
        System.out.println("Base fee: Rs. " + bill.baseFee);
        System.out.println("Amount payable: Rs. " + bill.total);
        bill.pay();
        System.out.println("Payment status: " + bill.status);
        centre.dailySummary();
    }
}
