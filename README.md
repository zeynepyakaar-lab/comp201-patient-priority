# Patient Priority Queue (Comparable & Comparator)

Java implementation demonstrating `Comparable<Patient>` and `Comparator<Patient>` for ordering patients by priority level and arrival order.

## Files
- `Patient.java`: Model class implementing `Comparable` based on `priority`
- `PatientComparator.java`: Custom `Comparator` sorting by `priority` first, then `arrivalOrder`

## Compile
```bash
javac Patient.java PatientComparator.java
```
