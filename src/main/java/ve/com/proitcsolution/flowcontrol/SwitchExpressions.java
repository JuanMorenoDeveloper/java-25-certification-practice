package ve.com.proitcsolution.flowcontrol;

public class SwitchExpressions {
    public int getDaysInMonth(int month, int year) {
        return switch (month) {
            case 2 -> java.time.Year.isLeap(year) ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
    }
}
