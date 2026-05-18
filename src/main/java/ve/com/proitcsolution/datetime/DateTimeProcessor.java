package ve.com.proitcsolution.datetime;

import java.time.ZonedDateTime;
import java.time.Duration;

public class DateTimeProcessor {
    public ZonedDateTime addDurationToZonedDateTime(ZonedDateTime start, Duration duration) {
        return start.plus(duration);
    }
}
