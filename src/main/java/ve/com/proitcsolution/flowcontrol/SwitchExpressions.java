package ve.com.proitcsolution.flowcontrol;

public class SwitchExpressions {
    /**
     * Exam Topic: Flow Control (Switch Expressions)
     * Task: Implement a switch expression to return the correct number of days in a month.
     * Note: Use Java's switch expression syntax (->) and handle leap years for February.
     */
    public int getDaysInMonth(int month, int year) {
        return switch (month) {
            case 2 -> java.time.Year.isLeap(year) ? 29 : 28;
            case 4, 6, 9, 11 -> 30;
            default -> 31;
        };
    }

    /**
     * Exam Topic: Flow Control (Pattern Matching with Guards)
     * Task: Implement a switch expression matching over 'Object input'.
     * - If input is a String longer than 5 characters, return "Long string".
     * - If input is a String <= 5 characters, return "Short string".
     * - If input is an Integer, return "Integer: " + i.
     * - Otherwise return "Unknown".
     */
    public String processInputWithGuards(Object input) {
        return switch (input) {
            case String s when s.length() > 5 -> "Long string";
            case String s -> "Short string";
            case Integer i -> "Integer: " + i;
            default -> "Unknown";
        };
    }

    /**
     * Exam Topic: Flow Control (Yield Keyword)
     * Task: Implement a switch expression that uses multi-line blocks requiring 'yield'.
     * - For "ADD", return a + b.
     * - For "MULTIPLY", return a * b.
     * - Default is 0.
     */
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
