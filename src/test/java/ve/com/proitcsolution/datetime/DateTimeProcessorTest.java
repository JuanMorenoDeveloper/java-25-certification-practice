package ve.com.proitcsolution.datetime;

import org.junit.jupiter.api.Test;
import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import static org.assertj.core.api.Assertions.assertThat;

class DateTimeProcessorTest {
    @Test
    void testAddDurationToZonedDateTime() {
        DateTimeProcessor processor = new DateTimeProcessor();
        ZonedDateTime start = ZonedDateTime.of(2026, 5, 17, 10, 0, 0, 0, ZoneId.of("America/New_York"));
        ZonedDateTime result = processor.addDurationToZonedDateTime(start, Duration.ofHours(5));
        
        assertThat(result).isNotNull();
        assertThat(result.getHour()).isEqualTo(15);
    }
}
