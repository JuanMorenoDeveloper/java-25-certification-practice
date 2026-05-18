package ve.com.proitcsolution.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;

public class StreamProcessor {
    public List<String> filterAndTransform(List<String> input) {
        return input.stream()
                .filter(s -> s.length() > 5)
                .map(String::toUpperCase)
                .toList();
    }

    public Map<String, Integer> processWithTeeing(List<Integer> numbers) {
        return numbers.stream().collect(Collectors.teeing(
            Collectors.minBy(Integer::compareTo),
            Collectors.maxBy(Integer::compareTo),
            (min, max) -> Map.of("min", min.orElse(0), "max", max.orElse(0))
        ));
    }

    public List<List<Integer>> processWithGatherersWindow(List<Integer> numbers) {
        return numbers.stream()
                .gather(Gatherers.windowFixed(2))
                .toList();
    }
}
