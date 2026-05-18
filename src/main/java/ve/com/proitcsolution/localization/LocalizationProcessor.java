package ve.com.proitcsolution.localization;

import java.util.Locale;
import java.text.NumberFormat;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class LocalizationProcessor {
    public String formatCurrency(double amount, Locale locale) {
        return NumberFormat.getCurrencyInstance(locale).format(amount);
    }

    public String formatMessage(String pattern, Object... args) {
        return MessageFormat.format(pattern, args);
    }

    public String formatDate(LocalDate date, Locale locale) {
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale);
        return date.format(formatter);
    }
}
