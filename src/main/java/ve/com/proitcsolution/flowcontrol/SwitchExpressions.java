package ve.com.proitcsolution.flowcontrol;

public class SwitchExpressions {
    public int getDaysInMonth(int month, int year) {
        return switch (month) {
            case 2 -> java.time.Year.isLeap(year) ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
    }

    public String processInputWithGuards(Object input) {
        return null; // use pattern matching with 'when'
    }

    public int complexSwitchWithYield(String operation, int a, int b) {
        return 0; // use yield inside switch blocks
    }
}
