# Q2 – Select Data Types and Represent the Data (4 Marks)

| Data | Java type | Reason |
|---|---|---|
| Patient ID | `String` | May contain letters or leading zeroes; not used for arithmetic |
| Age | `int` | Whole number; validate 0–120 |
| Appointment date/time | `LocalDateTime` | Type-safe date and time |
| Token number | `long` | Positive sequence with greater range than `int` |
| Consultation fee | `BigDecimal` | Exact decimal currency arithmetic |
| Payment status | `enum PaymentStatus` | Restricts values to known states |
| Patient category | `enum PatientCategory` | Restricts category values |

## Jagged-array sample

```java
String[] doctorIds = {"D101", "D102", "D103"};
String[][] timeSlots = {
    {"09:00", "09:30", "10:00"},
    {"10:00", "10:30"},
    {"09:00", "11:00", "11:30", "12:00"}
};
String[][] waitingLists = {
    {"P001", "P004"},
    {"P002"},
    {"P003", "P005", "P006"}
};
```

Each row belongs to one doctor; row lengths can differ because doctors have different schedules.

## Validation and risks

- Trim text and reject blank IDs.
- Parse age with `Integer.parseInt()` in a `try-catch`; reject values outside 0–120.
- Parse date/time using `DateTimeFormatter`; reject invalid or past appointments.
- Construct currency from a string using `new BigDecimal(input)` and reject negative values.
- Ensure tokens are positive and unique within branch/date.
- `float`/`double` can introduce currency rounding errors; use `BigDecimal`.
- A very large `int` token counter can overflow; use `long` and a daily reset policy.

**Sample:** Patient P001, age 68, category SENIOR; doctor D101, General Medicine, fee ₹500.00; appointment 23-12-2026 10:00; token 12; payment status UNPAID.
