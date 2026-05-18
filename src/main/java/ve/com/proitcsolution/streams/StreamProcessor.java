package ve.com.proitcsolution.streams;

import java.util.List;

public class StreamProcessor {
    public List<String> filterAndTransform(List<String> input) {
        return input.stream()
                .filter(s -> s.length() > 5)
                .map(String::toUpperCase)
                .toList();
    }
}
