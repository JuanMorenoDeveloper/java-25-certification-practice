package ve.com.proitcsolution.flowcontrol;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class SwitchExpressionsTest {
    @Test
    void testGetDaysInMonth() {
        SwitchExpressions processor = new SwitchExpressions();
        assertThat(processor.getDaysInMonth(2, 2024)).isEqualTo(29); // Leap year
        assertThat(processor.getDaysInMonth(4, 2023)).isEqualTo(30);
    }

    @Test
    void testProcessInputWithGuards() {
        SwitchExpressions processor = new SwitchExpressions();
        assertThat(processor.processInputWithGuards("Short")).isEqualTo("Short string");
        assertThat(processor.processInputWithGuards("A very long string")).isEqualTo("Long string");
        assertThat(processor.processInputWithGuards(100)).isEqualTo("Integer: 100");
    }

    @Test
    void testComplexSwitchWithYield() {
        SwitchExpressions processor = new SwitchExpressions();
        assertThat(processor.complexSwitchWithYield("ADD", 5, 3)).isEqualTo(8);
        assertThat(processor.complexSwitchWithYield("MULTIPLY", 5, 3)).isEqualTo(15);
    }
}
