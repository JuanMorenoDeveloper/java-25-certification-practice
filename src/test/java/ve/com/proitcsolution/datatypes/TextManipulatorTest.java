package ve.com.proitcsolution.datatypes;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class TextManipulatorTest {
    @Test
    void testCreateTextBlock() {
        TextManipulator manipulator = new TextManipulator();
        String result = manipulator.createTextBlock();
        assertThat(result)
            .isNotNull()
            .contains("Hello")
            .contains("Java 25");
    }
}
