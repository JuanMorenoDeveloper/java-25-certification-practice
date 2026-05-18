package ve.com.proitcsolution.exceptions;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExceptionProcessorTest {
    @Test
    void testProcessWithMultiCatch() {
        ExceptionProcessor processor = new ExceptionProcessor();
        assertThatCode(() -> processor.processWithMultiCatch()).doesNotThrowAnyException();
    }

    @Test
    void testProcessWithTryWithResourcesAndSuppressed() {
        ExceptionProcessor processor = new ExceptionProcessor();
        assertThatThrownBy(() -> processor.processWithTryWithResourcesAndSuppressed())
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Main exception")
                .hasSuppressedException(new IllegalStateException("Close exception"));
    }
}
