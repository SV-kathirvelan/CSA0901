package model;

import java.math.BigDecimal;

public class Doctor {
    private final String doctorId;
    private final BigDecimal fee;

    public Doctor(String doctorId, BigDecimal fee) {
        if (doctorId == null || doctorId.isBlank() || fee == null || fee.signum() < 0)
            throw new IllegalArgumentException("Invalid doctor or fee");
        this.doctorId = doctorId;
        this.fee = fee;
    }

    public String getDoctorId() { return doctorId; }
    public BigDecimal getFee() { return fee; }
}
