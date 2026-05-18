package ve.com.proitcsolution.oop;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class ShapeProcessorTest {
    @Test
    void testCalculateAreaWithPatternMatching() {
        ShapeProcessor processor = new ShapeProcessor();
        Circle circle = new Circle(10.0);
        assertThat(processor.calculateArea(circle)).isEqualTo(Math.PI * 100.0);
    }
}
