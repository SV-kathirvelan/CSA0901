# Q9 – Apply Encapsulation, Packages and Validation (6 Marks)

## Package structure

```text
src/
  model/        Patient.java, Doctor.java, Appointment.java, Bill.java
  service/      AppointmentService.java, QueueService.java, BillingService.java
  application/  Main.java
```

The model package contains data and domain rules; service contains booking, queue and billing use cases; application contains program entry and user interaction.

## Access control

- Fields: `private` to prevent direct modification.
- Constructors: `public` when objects are created from other packages; package-private for internal construction.
- Getters: `public` for safe read access.
- Validated update methods: `public`.
- Helper methods: `private`.
- `protected`: only when subclass access is required.

The runnable package example validates blank IDs, blank names, ages outside 0–120 and negative fees. Appointment booking checks for a doctor/time conflict before storing the booking. In a database-backed application, check and insert should occur in one transaction.
