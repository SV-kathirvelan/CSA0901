# Q6 – Build an Inheritance Hierarchy (4 Marks)

All patient categories share ID, name and age. `WalkInPatient`, `AppointmentPatient` and `EmergencyPatient` inherit those common fields and specialise behaviour. A subclass constructor calls `super(...)`, so the parent constructor runs before the subclass constructor.

## UML-style diagram

```text
                  BasePatient
                 /     |      \
                /      |       \
       WalkInPatient AppointmentPatient EmergencyPatient
                         |                    |
                  appointmentTime       emergencyLevel
```

Inheritance demonstrates the required hierarchy. In a larger system, composition with a `PriorityPolicy` may be more flexible because a senior citizen can also be a walk-in patient.
