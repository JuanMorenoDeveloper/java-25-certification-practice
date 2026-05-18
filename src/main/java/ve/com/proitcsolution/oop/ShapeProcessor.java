package ve.com.proitcsolution.oop;

public class ShapeProcessor {
    public double calculateArea(Shape shape) {
        if (shape instanceof Circle c) {
            return Math.PI * c.radius() * c.radius();
        }
        return 0.0;
    }
}
