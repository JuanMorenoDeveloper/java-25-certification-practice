package ve.com.proitcsolution.exceptions;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThatCode;

class ExceptionProcessorTest {
    @Test
    void testProcessWithMultiCatch() {
        ExceptionProcessor processor = new ExceptionProcessor();
        assertThatCode(() -> processor.processWithMultiCatch()).doesNotThrowAnyException();
    }
}
