package ve.com.proitcsolution.datetime;

import java.time.ZonedDateTime;
import java.time.Duration;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

public class DateTimeProcessor {
    /**
     * Exam Topic: DateTime (Duration and Period)
     * Task: Add the given Duration to the ZonedDateTime.
     */
    public ZonedDateTime addDurationToZonedDateTime(ZonedDateTime start, Duration duration) {
        return start.plus(duration);
    }

    /**
     * Exam Topic: DateTime (Temporal Adjusters)
     * Task: Find the next Tuesday following the provided date.
     */
    public ZonedDateTime findNextTuesday(ZonedDateTime start) {
        return start.with(TemporalAdjusters.next(DayOfWeek.TUESDAY));
    }

    /**
     * Exam Topic: DateTime (DST Transitions)
     * Task: Add exactly one logical day (not 24 hours) to a ZonedDateTime,
     * preserving local time across a Daylight Saving Time transition.
     */
    public ZonedDateTime addOneDayCrossingDST(ZonedDateTime start) {
        return start.plusDays(1);
    }
}
