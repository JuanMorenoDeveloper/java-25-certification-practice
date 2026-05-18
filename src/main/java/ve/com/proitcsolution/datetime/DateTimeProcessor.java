package ve.com.proitcsolution.datetime;

import java.time.ZonedDateTime;
import java.time.Duration;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

public class DateTimeProcessor {
    public ZonedDateTime addDurationToZonedDateTime(ZonedDateTime start, Duration duration) {
        return start.plus(duration);
    }

    public ZonedDateTime findNextTuesday(ZonedDateTime start) {
        return start.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
    }

    public ZonedDateTime addOneDayCrossingDST(ZonedDateTime start) {
        return start.plusDays(1);
    }
}
