package ve.com.proitcsolution.datatypes;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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

    @Test
    void testFormatWithStripIndent() {
        TextManipulator manipulator = new TextManipulator();
        String raw = "   Line 1\\n   Line 2";
        String result = manipulator.formatWithStripIndent(raw);
        assertThat(result).isEqualTo("Line 1\nLine 2");
    }

    @Test
    void testSafeMultiply() {
        TextManipulator manipulator = new TextManipulator();
        assertThat(manipulator.safeMultiply(2, 3)).isEqualTo(6);
        assertThatThrownBy(() -> manipulator.safeMultiply(Integer.MAX_VALUE, 2))
                .isInstanceOf(ArithmeticException.class);
    }
}
