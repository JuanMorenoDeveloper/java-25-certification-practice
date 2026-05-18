package ve.com.proitcsolution.examstyle;

import java.util.List;
import java.util.stream.Stream;

public class TrickyConceptsProcessor {

    public int parseAndSum(String num1, String num2) {
        return 0; // Implement logic catching NumberFormatException using unnamed variable '_'
    }

    public interface InterfaceA { 
        default String greet() { return "Hello from A"; } 
    }
    public interface InterfaceB { 
        default String greet() { return "Hello from B"; } 
    }
    public static class ConflictResolver implements InterfaceA, InterfaceB {
        @Override
        public String greet() {
            return null; // Resolve conflict by returning InterfaceB's greet
        }
    }

    public void addElementToUnmodifiable(List<String> list, String element) {
        // Attempt to add element to the list
    }

    public long countAndMax(Stream<Integer> stream) {
        return 0; // Test stream reuse exception
    }

    public boolean isSameReference(String s1, String s2) {
        return false; // Test String interning
    }

    public int calculateWithEffectivelyFinal() {
        return 0; // Test lambda shadowing
    }
}
