package ve.com.proitcsolution.examstyle;

import java.util.List;
import java.util.stream.Stream;

public class TrickyConceptsProcessor {

    /**
     * Exam Topic: Unnamed Variables (_)
     * Task: Parse both numbers. If a NumberFormatException is thrown,
     * catch it using the unnamed variable '_' and return -1.
     */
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
        /**
         * Exam Topic: Interface Inheritance Conflicts
         * Task: Resolve the default method conflict by returning InterfaceB's greet.
         */
        @Override
        public String greet() {
            return null; // Resolve conflict by returning InterfaceB's greet
        }
    }

    /**
     * Exam Topic: Immutable Collections
     * Task: Attempt to add the element to the provided list.
     * The test will verify if UnsupportedOperationException is thrown.
     */
    public void addElementToUnmodifiable(List<String> list, String element) {
        // Attempt to add element to the list
    }

    /**
     * Exam Topic: Streams (Statefulness)
     * Task: Call .count() and then .max() on the same stream.
     * Catch the IllegalStateException and return -1L.
     */
    public long countAndMax(Stream<Integer> stream) {
        return 0; // Test stream reuse exception
    }

    /**
     * Exam Topic: String Interning
     * Task: Use reference equality (==) to test if s1 and s2 point to the same object.
     */
    public boolean isSameReference(String s1, String s2) {
        return false; // Test String interning
    }

    /**
     * Exam Topic: Variable Shadowing / Effectively Final
     * Task: Create an IntUnaryOperator that multiplies by the 'multiplier' variable.
     */
    public int calculateWithEffectivelyFinal() {
        return 0; // Test lambda shadowing
    }
}
