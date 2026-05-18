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
        try {
            return Integer.parseInt(num1) + Integer.parseInt(num2);
        } catch (NumberFormatException _) {
            return -1;
        }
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
            return InterfaceB.super.greet();
        }
    }

    /**
     * Exam Topic: Immutable Collections
     * Task: Attempt to add the element to the provided list.
     * The test will verify if UnsupportedOperationException is thrown.
     */
    public void addElementToUnmodifiable(List<String> list, String element) {
        list.add(element);
    }

    /**
     * Exam Topic: Streams (Statefulness)
     * Task: Call .count() and then .max() on the same stream.
     * Catch the IllegalStateException and return -1L.
     */
    public long countAndMax(Stream<Integer> stream) {
        try {
            long count = stream.count();
            stream.max(Integer::compareTo); // This will throw IllegalStateException
            return count;
        } catch (IllegalStateException e) {
            return -1L;
        }
    }

    /**
     * Exam Topic: String Interning
     * Task: Use reference equality (==) to test if s1 and s2 point to the same object.
     */
    public boolean isSameReference(String s1, String s2) {
        return s1 == s2;
    }

    /**
     * Exam Topic: Variable Shadowing / Effectively Final
     * Task: Create an IntUnaryOperator that multiplies by the 'multiplier' variable.
     */
    public int calculateWithEffectivelyFinal() {
        int multiplier = 2;
        // multiplier is effectively final here, so it can be used in the lambda
        java.util.function.IntUnaryOperator op = x -> x * multiplier;
        return op.applyAsInt(5);
    }
}
