package ve.com.proitcsolution.localization;

import org.junit.jupiter.api.Test;
import java.util.Locale;
import java.time.LocalDate;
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

    @Test
    void testFormatMessage() {
        LocalizationProcessor processor = new LocalizationProcessor();
        String result = processor.formatMessage("Hello {0}, you have {1} messages.", "Alice", 5);
        assertThat(result).isEqualTo("Hello Alice, you have 5 messages.");
    }

    @Test
    void testFormatDate() {
        LocalizationProcessor processor = new LocalizationProcessor();
        LocalDate date = LocalDate.of(2026, 5, 17);
        String result = processor.formatDate(date, Locale.GERMANY);
        // German LONG format usually looks like "17. Mai 2026"
        assertThat(result).isNotNull().contains("17. Mai 2026");
    }
}
