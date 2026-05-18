package ve.com.proitcsolution.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

public class StreamProcessor {
    /**
     * Exam Topic: Streams (Basic Operations)
     * Task: Filter the input to keep strings with length > 3, then convert them to uppercase.
     */
    public List<String> filterAndTransform(List<String> input) {
        return input.stream()
                .filter(s -> s.length() > 5)
                .map(String::toUpperCase)
                .toList();
    }

    /**
     * Exam Topic: Streams (Teeing Collector)
     * Task: Use Collectors.teeing to simultaneously compute the min and max of the numbers,
     * returning them in a Map with keys "min" and "max".
     */
    public Map<String, Integer> processWithTeeing(List<Integer> numbers) {
        return numbers.stream().collect(Collectors.teeing(
            Collectors.minBy(Integer::compareTo),
            Collectors.maxBy(Integer::compareTo),
            (min, max) -> Map.of("min", min.orElse(0), "max", max.orElse(0))
        ));
    }

    /**
     * Exam Topic: Streams (Gatherers)
     * Task: Use Gatherers.windowFixed(2) to group the numbers into sublists of size 2.
     */
    public List<List<Integer>> processWithGatherersWindow(List<Integer> numbers) {
        return numbers.stream()
                .gather(Gatherers.windowFixed(2))
                .toList();
    }
}
