package ve.com.proitcsolution.localization;

import java.util.Locale;
import java.text.NumberFormat;

public class LocalizationProcessor {
    public String formatCurrency(double amount, Locale locale) {
        return NumberFormat.getCurrencyInstance(locale).format(amount);
    }
}
