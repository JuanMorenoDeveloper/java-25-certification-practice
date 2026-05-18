package ve.com.proitcsolution.oop;

public class ShapeProcessor {
    /**
     * Exam Topic: OOP (Sealed Classes & Pattern Matching)
     * Task: Assume Shape is a sealed interface. Calculate the area based on the actual shape.
     * Use pattern matching to handle subclasses (e.g., Circle, Rectangle).
     */
    public double calculateArea(Shape shape) {
        if (shape instanceof Circle c) {
            return Math.PI * c.radius() * c.radius();
        }
        return 0.0;
    }
}
