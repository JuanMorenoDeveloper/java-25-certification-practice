package ve.com.proitcsolution.streams;

import org.junit.jupiter.api.Test;
import java.util.List;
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
}
