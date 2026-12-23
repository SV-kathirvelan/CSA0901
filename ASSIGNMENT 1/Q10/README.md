# Q10 – Integrate, Test and Adapt the System (12 Marks)

This console prototype demonstrates patient registration, token allocation, appointment booking, queue priority, billing, payment and a daily summary. It also includes the extension: tele-consultation appointment mode and a separate fee-policy interface for eligible-patient subsidy.

## Compile and run

```bash
cd src
javac -d ../out healthcentre/*.java
java -cp ../out healthcentre.HealthCentreApp
```

## Test plan

| ID | Test | Expected result |
|---|---|---|
| T01 | Register valid patient | Registration succeeds and token is issued |
| T02 | Duplicate patient ID | Rejected |
| T03 | Age below zero | Rejected |
| T04 | Book future doctor slot | Accepted |
| T05 | Book same doctor/time again | Rejected |
| T06 | Emergency, senior and walk-in queue | Emergency, then senior, then walk-in |
| T07 | Empty queue | Returns no patient |
| T08 | Negative doctor fee | Rejected |
| T09 | Eligible patient, ₹500 fee, 20% policy | Payable ₹400.00 |
| T10 | Mark bill paid and summarize | Paid revenue includes ₹400.00 |

The program prints actual results when run. Verify them locally and retain your console output as evidence.

## New requirements and design decision

Retain and extend the model. Patient, doctor, queue and bill relationships remain valid. Add `ConsultationMode` to appointments and use `FeePolicy` implementations for standard and subsidised billing. Both in-person and tele-consultation bookings reserve the same doctor/time slot. This limits changes and keeps fee rules separate from patient data.

## Limitations

The prototype uses in-memory collections. A production version needs persistent database storage, transaction-safe booking, authentication, secure tele-consultation integration, notification delivery, audit records and configurable centre policies.
