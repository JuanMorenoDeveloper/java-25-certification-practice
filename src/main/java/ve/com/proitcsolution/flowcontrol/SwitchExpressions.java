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
        return switch (input) {
            case String s when s.length() > 5 -> "Long string";
            case String s -> "Short string";
            case Integer i -> "Integer: " + i;
            default -> "Unknown";
        };
    }

    public int complexSwitchWithYield(String operation, int a, int b) {
        return switch (operation) {
            case "ADD" -> {
                yield a + b;
            }
            case "MULTIPLY" -> {
                yield a * b;
            }
            default -> 0;
        };
    }
}
