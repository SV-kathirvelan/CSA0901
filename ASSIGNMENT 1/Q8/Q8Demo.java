import java.math.BigDecimal;

abstract class AbstractPatient {
    protected final String patientId;
    protected final String name;

    AbstractPatient(String patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    public abstract int calculatePriority();

    public void displayName() {
        System.out.println(name);
    }
}

interface Notifiable {
    void sendNotification(String message);

    default void sendAppointmentReminder() {
        sendNotification("Reminder: your appointment is scheduled.");
    }

    static boolean isValidContact(String contact) {
        return contact != null && !contact.isBlank();
    }
}

interface Payable {
    void pay(BigDecimal amount);
}

class RegisteredPatient extends AbstractPatient implements Notifiable, Payable {
    RegisteredPatient(String id, String name) {
        super(id, name);
    }

    @Override public int calculatePriority() { return 1; }

    @Override public void sendNotification(String message) {
        System.out.println("Notification: " + message);
    }

    @Override public void pay(BigDecimal amount) {
        System.out.println("Payment received: " + amount);
    }
}

public class Q8Demo {
    public static void main(String[] args) {
        RegisteredPatient patient = new RegisteredPatient("P001", "Arun");
        patient.displayName();
        patient.sendAppointmentReminder();
        patient.pay(new BigDecimal("500.00"));
        System.out.println("Valid contact: " + Notifiable.isValidContact("arun@example.com"));
    }
}
