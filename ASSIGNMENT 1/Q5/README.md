# Q5 – Apply Static Members and Object Life Cycle (4 Marks)

`nextToken` and a process-wide registration count are class-level values, so they can be static. A single static counter is not suitable as the authoritative counter for multiple branches: branches may share a sequence, and values disappear on application restart. A database key such as `(branchId, serviceDate)` with transactional updates is safer.

An object is created with `new`; references keep it reachable. When no reachable reference points to it, it becomes eligible for garbage collection. Collection timing is controlled by the JVM.
