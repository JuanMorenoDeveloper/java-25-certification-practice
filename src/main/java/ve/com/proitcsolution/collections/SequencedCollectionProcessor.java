package ve.com.proitcsolution.collections;

import java.util.List;
import java.util.Map;
import java.util.SequencedMap;

public class SequencedCollectionProcessor {
    /**
     * Exam Topic: Collections (Sequenced Collections)
     * Task: Retrieve the first element of the SequencedCollection (List) natively.
     */
    public Object getFirstElement(List<String> list) {
        return list.getFirst();
    }

    /**
     * Exam Topic: Collections (Sequenced Collections)
     * Task: Retrieve the last entry of the SequencedMap natively.
     */
    public Map.Entry<String, String> getLastEntry(SequencedMap<String, String> map) {
        return map.lastEntry();
    }

    /**
     * Exam Topic: Collections (Map APIs)
     * Task: Update the map dynamically.
     * - Compute "A" to be 10 if it is absent.
     * - Merge "B" by adding 5 to its current value.
     */
    public void computeAndMerge(Map<String, Integer> map) {
        map.computeIfAbsent("A", k -> 10);
        map.merge("B", 5, Integer::sum);
    }
}
