package service;

import java.math.BigDecimal;

public class BillingService {
    public BigDecimal validateFee(BigDecimal fee) {
        if (fee == null || fee.signum() < 0)
            throw new IllegalArgumentException("Fee cannot be negative");
        return fee;
    }
}
