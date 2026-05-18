package ve.com.proitcsolution.streams;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

class StreamProcessorTest {
    @Test
    void testFilterAndTransform() {
        StreamProcessor processor = new StreamProcessor();
        List<String> input = List.of("apple", "banana", "cherry", "date");
        // E.g., filter words > 5 length, convert to uppercase
        List<String> result = processor.filterAndTransform(input);
        assertThat(result).containsExactly("BANANA", "CHERRY");
    }

    @Test
    void testProcessWithTeeing() {
        StreamProcessor processor = new StreamProcessor();
        List<Integer> input = List.of(1, 5, 10, 2);
        Map<String, Integer> result = processor.processWithTeeing(input);
        
        assertThat(result).isNotNull();
        assertThat(result.get("min")).isEqualTo(1);
        assertThat(result.get("max")).isEqualTo(10);
    }

    @Test
    void testProcessWithGatherersWindow() {
        StreamProcessor processor = new StreamProcessor();
        List<Integer> input = List.of(1, 2, 3, 4, 5);
        List<List<Integer>> result = processor.processWithGatherersWindow(input);
        
        assertThat(result).isNotNull().hasSize(3);
        assertThat(result.get(0)).containsExactly(1, 2);
        assertThat(result.get(2)).containsExactly(5);
    }
}
