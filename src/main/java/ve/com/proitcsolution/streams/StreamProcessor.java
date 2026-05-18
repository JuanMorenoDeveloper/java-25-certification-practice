package ve.com.proitcsolution.streams;

import java.util.List;
import java.util.Map;

public class StreamProcessor {
    /**
     * Exam Topic: Streams (Basic Operations)
     * Task: Filter the input to keep strings with length > 3, then convert them to uppercase.
     */
    public List<String> filterAndTransform(List<String> input) {
        return null;
    }

    /**
     * Exam Topic: Streams (Teeing Collector)
     * Task: Use Collectors.teeing to simultaneously compute the min and max of the numbers,
     * returning them in a Map with keys "min" and "max".
     */
    public Map<String, Integer> processWithTeeing(List<Integer> numbers) {
        return null; // use Collectors.teeing to return map with "min" and "max"
    }

    /**
     * Exam Topic: Streams (Gatherers)
     * Task: Use Gatherers.windowFixed(2) to group the numbers into sublists of size 2.
     */
    public List<List<Integer>> processWithGatherersWindow(List<Integer> numbers) {
        return null; // use Gatherers.windowFixed(2)
    }
}
