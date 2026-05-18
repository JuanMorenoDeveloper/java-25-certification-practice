package ve.com.proitcsolution.datetime;

import java.time.ZonedDateTime;
import java.time.Duration;

public class DateTimeProcessor {
    public ZonedDateTime addDurationToZonedDateTime(ZonedDateTime start, Duration duration) {
        return start.plus(duration);
    }

    public ZonedDateTime findNextTuesday(ZonedDateTime start) {
        return null; // use TemporalAdjusters.next(DayOfWeek.TUESDAY)
    }

    public ZonedDateTime addOneDayCrossingDST(ZonedDateTime start) {
        return null; // use plusDays(1) or plus(Period.ofDays(1)) vs plusHours(24)
    }
}
