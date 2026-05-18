package ve.com.proitcsolution.datatypes;

public class TextManipulator {
    public String createTextBlock() {
        return """
               Hello, this is
               Java 25 text block!
               """;
    }

    public String formatWithStripIndent(String input) {
        return input.translateEscapes().stripIndent();
    }

    public int safeMultiply(int a, int b) {
        return Math.multiplyExact(a, b);
    }
}
