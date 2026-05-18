package ve.com.proitcsolution.oop;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ShapeProcessorTest {
    @Test
    void testCalculateAreaWithPatternMatching() {
        ShapeProcessor processor = new ShapeProcessor();
        // Assume you will create a record Circle(double radius) that implements Shape
        // We use String here as a placeholder until the record is created.
        // Once the record is created, change this test to use the record.
        assertThat(processor.calculateArea("Placeholder")).isEqualTo(0.0);
    }
}
