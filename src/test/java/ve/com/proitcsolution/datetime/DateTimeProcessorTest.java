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

    @Test
    void testFindNextTuesday() {
        DateTimeProcessor processor = new DateTimeProcessor();
        // 2026-05-17 is a Sunday
        ZonedDateTime start = ZonedDateTime.of(2026, 5, 17, 10, 0, 0, 0, ZoneId.of("UTC"));
        ZonedDateTime result = processor.findNextTuesday(start);
        
        assertThat(result).isNotNull();
        assertThat(result.getDayOfMonth()).isEqualTo(19);
        assertThat(result.getDayOfWeek().getValue()).isEqualTo(2); // Tuesday
    }

    @Test
    void testAddOneDayCrossingDST() {
        DateTimeProcessor processor = new DateTimeProcessor();
        // US Eastern DST starts on 2026-03-08 at 2:00 AM (clock jumps to 3:00 AM)
        ZonedDateTime start = ZonedDateTime.of(2026, 3, 8, 1, 0, 0, 0, ZoneId.of("America/New_York"));
        
        // Adding 1 period day preserves local time (1:00 AM next day)
        // Note: During the transition, if we added across the gap, it would adjust.
        ZonedDateTime result = processor.addOneDayCrossingDST(start);
        
        assertThat(result).isNotNull();
        assertThat(result.getHour()).isEqualTo(1); // Should still be 1 AM on March 9
        assertThat(Duration.between(start, result).toHours()).isEqualTo(23); // Only 23 hours elapsed!
    }
}
