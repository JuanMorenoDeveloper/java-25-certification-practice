package ve.com.proitcsolution.oop;

public record PersonRecord(String name, int age) {
    // Note: To pass the tests, you must implement a compact constructor
    // that throws IllegalArgumentException if age is negative.
}
