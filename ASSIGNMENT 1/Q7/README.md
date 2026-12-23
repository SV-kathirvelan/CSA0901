# Q7 – Override Behaviour and Use Polymorphism (4 Marks)

The parent class overloads `calculatePriority(boolean)` and `calculatePriority()`. Subclasses override the no-argument method. A parent-type array demonstrates runtime dispatch: Java executes the method belonging to the actual object.

- `@Override` lets the compiler verify the override.
- `final` prevents overriding (or inheritance when applied to a class).
- `equals()` defines logical equality.
- `hashCode()` must agree with `equals()`; equal objects must have equal hash codes.
