class QueuePatient {
    protected final String name;
    QueuePatient(String name) { this.name = name; }

    public int calculatePriority() { return 1; }

    // Overloading: same method name, different parameter list.
    public int calculatePriority(boolean senior) {
        return senior ? 2 : 1;
    }
}

class SeniorQueuePatient extends QueuePatient {
    SeniorQueuePatient(String name) { super(name); }
    @Override public int calculatePriority() { return 2; }
}

class EmergencyQueuePatient extends QueuePatient {
    EmergencyQueuePatient(String name) { super(name); }
    @Override public int calculatePriority() { return 3; }
}

public class Q7Demo {
    public static void main(String[] args) {
        QueuePatient[] queue = {
            new QueuePatient("Ravi"),
            new SeniorQueuePatient("Lakshmi"),
            new EmergencyQueuePatient("Kumar")
        };

        for (QueuePatient patient : queue) {
            System.out.println(patient.name + " priority = " +
                               patient.calculatePriority());
        }

        QueuePatient patient = new QueuePatient("Arun");
        System.out.println("Overloaded result = " +
                           patient.calculatePriority(true));
    }
}
