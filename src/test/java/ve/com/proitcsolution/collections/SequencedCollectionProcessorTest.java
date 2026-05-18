package ve.com.proitcsolution.collections;

import org.junit.jupiter.api.Test;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SequencedMap;
import static org.assertj.core.api.Assertions.assertThat;

class SequencedCollectionProcessorTest {
    @Test
    void testGetFirstElement() {
        SequencedCollectionProcessor processor = new SequencedCollectionProcessor();
        List<String> list = List.of("A", "B", "C");
        assertThat(processor.getFirstElement(list)).isEqualTo("A");
    }

    @Test
    void testGetLastEntry() {
        SequencedCollectionProcessor processor = new SequencedCollectionProcessor();
        SequencedMap<String, String> map = new LinkedHashMap<>();
        map.put("1", "One");
        map.put("2", "Two");
        
        Map.Entry<String, String> entry = processor.getLastEntry(map);
        assertThat(entry).isNotNull();
        assertThat(entry.getKey()).isEqualTo("2");
    }

    @Test
    void testComputeAndMerge() {
        SequencedCollectionProcessor processor = new SequencedCollectionProcessor();
        Map<String, Integer> map = new LinkedHashMap<>();
        map.put("B", 10);
        
        processor.computeAndMerge(map);
        assertThat(map.get("A")).isEqualTo(10);
        assertThat(map.get("B")).isEqualTo(15);
    }
}
