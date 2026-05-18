package ve.com.proitcsolution.collections;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class SequencedCollectionProcessorTest {
    @Test
    void testGetFirstElement() {
        SequencedCollectionProcessor processor = new SequencedCollectionProcessor();
        List<String> list = List.of("A", "B", "C");
        assertThat(processor.getFirstElement(list)).isEqualTo("A");
    }
}
