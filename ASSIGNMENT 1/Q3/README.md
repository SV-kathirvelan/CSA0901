# Q3 – Develop the Decision and Iteration Logic (4 Marks)

## (a) Allocate the next available appointment slot

```text
ALGORITHM AllocateAppointment(patient, doctor, requestedDate)
    IF patient is NULL OR doctor is NULL THEN
        DISPLAY "Invalid patient or doctor"
        RETURN FAILURE
    END IF

    IF requestedDate is before current date-time THEN
        DISPLAY "Past appointment is not allowed"
        RETURN FAILURE
    END IF

    FOR each slot IN doctor.availableSlots
        IF slot.dateTime is on requestedDate THEN
            IF slot.isBooked = FALSE THEN
                IF no confirmed appointment uses slot.dateTime THEN
                    slot.isBooked <- TRUE
                    CREATE appointment for patient and doctor
                    DISPLAY "Appointment confirmed"
                    RETURN SUCCESS
                END IF
            END IF
        END IF
    END FOR

    DISPLAY "No slot available; add patient to waiting list or choose another date"
    RETURN FAILURE
END ALGORITHM
```

## (b) Select the next patient

```text
ALGORITHM SelectNextPatient(waitingQueue)
    IF waitingQueue is EMPTY THEN
        DISPLAY "No patients waiting"
        RETURN NULL
    END IF

    selected <- NULL
    FOR each patient IN waitingQueue
        IF patient is an emergency case THEN
            IF selected is NULL OR patient.arrivalTime is earlier THEN
                selected <- patient
            END IF
        END IF
    END FOR

    IF selected is NULL THEN
        FOR each patient IN waitingQueue
            IF patient is a senior citizen THEN
                IF selected is NULL OR patient.arrivalTime is earlier THEN
                    selected <- patient
                END IF
            END IF
        END FOR
    END IF

    IF selected is NULL THEN
        selected <- patient with earliest eligible appointment time
                    or earliest arrival time for walk-ins
    END IF

    REMOVE selected from waitingQueue
    RETURN selected
END ALGORITHM
```

## Decision and iteration statements

- `if–else`: validates input, checks slot availability and applies priority.
- `switch`: can select fee or payment rules by category/status.
- `break`: stops a search when a suitable free slot is found.
- `continue`: skips booked slots or slots outside the requested date.
- `return`: ends a method with success/failure or the selected patient.

Each loop visits a finite collection, so it terminates. Boundary cases include empty/full schedules, empty queues, invalid references and past appointment requests.
