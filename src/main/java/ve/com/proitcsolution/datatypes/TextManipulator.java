package ve.com.proitcsolution.datatypes;

public class TextManipulator {
    /**
     * Exam Topic: Datatypes & Strings (Text Blocks)
     * Task: Return a multiline string matching exactly:
     * "Hello, this is
     * Java 25 text block!"
     */
    public String createTextBlock() {
        return """
               Hello, this is
               Java 25 text block!
               """;
    }

    /**
     * Exam Topic: Datatypes & Strings (String API)
     * Task: Use the new String methods like stripIndent() and translateEscapes()
     * to properly format the input string.
     */
    public String formatWithStripIndent(String input) {
        return input.translateEscapes().stripIndent();
    }

    /**
     * Exam Topic: Math API (Overflow Handling)
     * Task: Multiply the arguments securely using the Math API so that
     * an exception is thrown on overflow.
     */
    public int safeMultiply(int a, int b) {
        return Math.multiplyExact(a, b);
    }
}
