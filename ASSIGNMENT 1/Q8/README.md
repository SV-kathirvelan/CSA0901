# Q8 – Introduce Abstraction and Interfaces (4 Marks)

`AbstractPatient` holds common state and an abstract priority method, so it cannot be instantiated directly. `Notifiable` and `Payable` represent independent capabilities. `RegisteredPatient` implements both interfaces. The default reminder method supplies reusable behaviour; the static contact validator is called through the interface name.
