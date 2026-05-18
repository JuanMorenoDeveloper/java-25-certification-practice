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
}
