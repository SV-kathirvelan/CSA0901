class BasePatient {
    protected final String patientId;
    protected final String name;
    protected final int age;

    BasePatient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    public int priority() { return 1; }
}

class WalkInPatient extends BasePatient {
    WalkInPatient(String id, String name, int age) {
        super(id, name, age);
    }
}

class AppointmentPatient extends BasePatient {
    private final String appointmentTime;

    AppointmentPatient(String id, String name, int age, String time) {
        super(id, name, age);
        this.appointmentTime = time;
    }

    @Override public int priority() { return 2; }
}

class EmergencyPatient extends BasePatient {
    private final String emergencyLevel;

    EmergencyPatient(String id, String name, int age, String level) {
        super(id, name, age);
        this.emergencyLevel = level;
    }

    @Override public int priority() { return 3; }
}

public class Q6Demo {
    public static void main(String[] args) {
        BasePatient[] patients = {
            new WalkInPatient("P1", "Arun", 30),
            new AppointmentPatient("P2", "Bala", 40, "10:00"),
            new EmergencyPatient("P3", "Chitra", 50, "HIGH")
        };
        for (BasePatient p : patients) {
            System.out.println(p.name + " priority = " + p.priority());
        }
    }
}
