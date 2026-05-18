package ve.com.proitcsolution.collections;

import java.util.List;
import java.util.Map;
import java.util.SequencedMap;

public class SequencedCollectionProcessor {
    public Object getFirstElement(List<String> list) {
        return list.getFirst();
    }

    public Map.Entry<String, String> getLastEntry(SequencedMap<String, String> map) {
        return null; // use map.lastEntry()
    }

    public void computeAndMerge(Map<String, Integer> map) {
        // computeIfAbsent key "A" with value 10
        // merge key "B" with value 5 using Integer::sum
    }
}
