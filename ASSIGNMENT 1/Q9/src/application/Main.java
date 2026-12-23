package application;

import java.math.BigDecimal;
import model.Patient;
import model.Doctor;
import service.BillingService;

public class Main {
    public static void main(String[] args) {
        Patient patient = new Patient("P001", "Arun", 68);
        Doctor doctor = new Doctor("D101", new BigDecimal("500.00"));
        BigDecimal fee = new BillingService().validateFee(doctor.getFee());

        System.out.println("Patient: " + patient.getName());
        System.out.println("Age: " + patient.getAge());
        System.out.println("Validated fee: Rs. " + fee);
    }
}
