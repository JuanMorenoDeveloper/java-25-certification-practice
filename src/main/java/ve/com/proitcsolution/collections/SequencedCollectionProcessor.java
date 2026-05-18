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
        return null;
    }

    /**
     * Exam Topic: Collections (Sequenced Collections)
     * Task: Retrieve the last entry of the SequencedMap natively.
     */
    public Map.Entry<String, String> getLastEntry(SequencedMap<String, String> map) {
        return null; // use map.lastEntry()
    }

    /**
     * Exam Topic: Collections (Map APIs)
     * Task: Update the map dynamically.
     * - Compute "A" to be 10 if it is absent.
     * - Merge "B" by adding 5 to its current value.
     */
    public void computeAndMerge(Map<String, Integer> map) {
        // computeIfAbsent key "A" with value 10
        // merge key "B" with value 5 using Integer::sum
    }
}
