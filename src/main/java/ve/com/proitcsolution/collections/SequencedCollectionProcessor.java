package ve.com.proitcsolution.collections;

import java.util.List;
import java.util.Map;
import java.util.SequencedMap;

public class SequencedCollectionProcessor {
    public Object getFirstElement(List<String> list) {
        return list.getFirst();
    }

    public Map.Entry<String, String> getLastEntry(SequencedMap<String, String> map) {
        return map.lastEntry();
    }

    public void computeAndMerge(Map<String, Integer> map) {
        map.computeIfAbsent("A", k -> 10);
        map.merge("B", 5, Integer::sum);
    }
}
