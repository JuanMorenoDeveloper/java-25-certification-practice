package ve.com.proitcsolution.localization;

import org.junit.jupiter.api.Test;
import java.util.Locale;
import static org.assertj.core.api.Assertions.assertThat;

class LocalizationProcessorTest {
    @Test
    void testFormatCurrency() {
        LocalizationProcessor processor = new LocalizationProcessor();
        // US Locale currency formatting
        String result = processor.formatCurrency(1000.50, Locale.US);
        // Checking for the dollar sign and formatted number
        assertThat(result).isNotNull().contains("$", "1,000.50");
    }
}
