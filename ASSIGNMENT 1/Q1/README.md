# Q1 – Analyse the Problem and Identify Objects (4 Marks)

## Inputs and outputs

| Inputs | Outputs |
|---|---|
| Patient ID, name, age and category | Registration confirmation and patient details |
| Doctor ID, name, specialisation and fee | Doctor schedule and available slots |
| Appointment date, time and mode | Confirmation or unavailable-slot message |
| Emergency status and arrival time | Queue order and next patient |
| Payment method and subsidy eligibility | Bill, payable amount and payment status |
| Daily registrations and consultations | Daily counts, revenue and pending queue |

## Candidate classes

| Class | Attributes | Responsibilities | Why required |
|---|---|---|---|
| Patient | patientId, name, age, category | Store and validate patient details | Represents a person receiving care |
| Doctor | doctorId, name, specialisation, fee, slots | Maintain schedule and availability | Holds doctor-specific information |
| Appointment | appointmentId, patient, doctor, dateTime, status, mode | Book, cancel and confirm | Connects a patient with a doctor |
| Bill | billId, patient, fee, discount, total, paid | Calculate and record payment | Separates billing from patient data |
| QueueManager | waiting list, token sequence | Issue tokens and select next patient | Centralises queue rules |
| HealthCentre | branchId, doctors, patients | Coordinate operations and daily summary | Represents the centre |
| FeePolicy | subsidy rules | Calculate payable amount | Allows fee rules to change independently |

Entities have identity (Patient, Doctor, Appointment). Attributes are their stored data (age, name, fee). Operations are actions such as `registerPatient()`, `bookAppointment()` and `generateDailySummary()`.

## Business rules and assumptions

1. Patient IDs are non-blank and unique within a branch.
2. Tokens are positive and unique for each branch and service date; the sequence restarts on a new service day.
3. A doctor cannot have two confirmed appointments at the same date and time.
4. Walk-in patients receive a token at registration.
5. Emergency cases have highest priority; senior citizens are ahead of ordinary walk-ins. Appointment patients are called close to their booked time.
6. Patients with equal priority are served by earlier arrival/registration time.
7. An emergency may interrupt the normal queue but does not silently cancel existing appointments.
8. Fees cannot be negative. A bill is generated after consultation or an approved billing event.
