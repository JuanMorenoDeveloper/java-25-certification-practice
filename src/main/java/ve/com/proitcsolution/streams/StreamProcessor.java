package ve.com.proitcsolution.streams;

import java.util.List;
import java.util.Map;

public class StreamProcessor {
    public List<String> filterAndTransform(List<String> input) {
        return input.stream()
                .filter(s -> s.length() > 5)
                .map(String::toUpperCase)
                .toList();
    }

    public Map<String, Integer> processWithTeeing(List<Integer> numbers) {
        return null; // use Collectors.teeing to return map with "min" and "max"
    }

    public List<List<Integer>> processWithGatherersWindow(List<Integer> numbers) {
        return null; // use Gatherers.windowFixed(2)
    }
}
