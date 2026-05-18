package ve.com.proitcsolution.datetime;

import java.time.ZonedDateTime;
import java.time.Duration;

public class DateTimeProcessor {
    /**
     * Exam Topic: DateTime (Duration and Period)
     * Task: Add the given Duration to the ZonedDateTime.
     */
    public ZonedDateTime addDurationToZonedDateTime(ZonedDateTime start, Duration duration) {
        return null;
    }

    /**
     * Exam Topic: DateTime (Temporal Adjusters)
     * Task: Find the next Tuesday following the provided date.
     */
    public ZonedDateTime findNextTuesday(ZonedDateTime start) {
        return null; // use TemporalAdjusters.next(DayOfWeek.TUESDAY)
    }

    /**
     * Exam Topic: DateTime (DST Transitions)
     * Task: Add exactly one logical day (not 24 hours) to a ZonedDateTime,
     * preserving local time across a Daylight Saving Time transition.
     */
    public ZonedDateTime addOneDayCrossingDST(ZonedDateTime start) {
        return null; // use plusDays(1) or plus(Period.ofDays(1)) vs plusHours(24)
    }
}
