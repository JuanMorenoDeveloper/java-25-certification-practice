package ve.com.proitcsolution.localization;

import java.util.Locale;
import java.text.NumberFormat;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class LocalizationProcessor {
    /**
     * Exam Topic: Localization (NumberFormat)
     * Task: Format the given amount as currency using the provided locale.
     */
    public String formatCurrency(double amount, Locale locale) {
        return NumberFormat.getCurrencyInstance(locale).format(amount);
    }

    /**
     * Exam Topic: Localization (MessageFormat)
     * Task: Format the given pattern with the provided arguments.
     */
    public String formatMessage(String pattern, Object... args) {
        return MessageFormat.format(pattern, args);
    }

    /**
     * Exam Topic: Localization (DateTimeFormatter)
     * Task: Format the date using the LONG format style localized to the provided locale.
     */
    public String formatDate(LocalDate date, Locale locale) {
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale);
        return date.format(formatter);
    }
}
