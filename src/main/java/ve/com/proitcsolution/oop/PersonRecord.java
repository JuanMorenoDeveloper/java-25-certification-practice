package ve.com.proitcsolution.oop;

public record PersonRecord(String name, int age) {
    /**
     * Exam Topic: OOP (Records)
     * Task: To pass the tests, you must implement a compact constructor
     * that throws IllegalArgumentException if age is negative.
     */
    public PersonRecord {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
    }
}
