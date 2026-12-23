package model;

public class Patient {
    private final String patientId;
    private String name;
    private int age;

    public Patient(String patientId, String name, int age) {
        if (patientId == null || patientId.isBlank())
            throw new IllegalArgumentException("Blank patient ID");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Blank name");
        if (age < 0 || age > 120)
            throw new IllegalArgumentException("Age must be 0 to 120");
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public void setAge(int age) {
        if (age < 0 || age > 120)
            throw new IllegalArgumentException("Invalid age");
        this.age = age;
    }
}
