package ve.com.proitcsolution.examstyle;

import java.util.List;
import java.util.stream.Stream;

public class TrickyConceptsProcessor {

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
        @Override
        public String greet() {
            return InterfaceB.super.greet();
        }
    }

    public void addElementToUnmodifiable(List<String> list, String element) {
        list.add(element);
    }

    public long countAndMax(Stream<Integer> stream) {
        try {
            long count = stream.count();
            stream.max(Integer::compareTo); // This will throw IllegalStateException
            return count;
        } catch (IllegalStateException e) {
            return -1L;
        }
    }

    public boolean isSameReference(String s1, String s2) {
        return s1 == s2;
    }

    public int calculateWithEffectivelyFinal() {
        int multiplier = 2;
        // multiplier is effectively final here, so it can be used in the lambda
        java.util.function.IntUnaryOperator op = x -> x * multiplier;
        return op.applyAsInt(5);
    }
}
