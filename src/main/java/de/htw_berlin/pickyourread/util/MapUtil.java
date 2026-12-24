package de.htw_berlin.pickyourread.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public abstract class MapUtil {

    public static <K, V> Map<K, V> zipToMap(List<K> keys, List<V> values) {
        try {
            return IntStream.range(0, keys.size()).boxed().collect(Collectors.toMap(keys::get, values::get));
        } catch (NullPointerException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static <K, V> Map<K, Map<String, V>> zipToPropMap(List<K> keys, String prop1, List<V> values1, String prop2, List<V> values2) {
        List<Map<String, V>> props = new ArrayList<Map<String, V>>(0);
        
        Iterator<V> it1 = values1.iterator();
        Iterator<V> it2 = values2.iterator();

        while( it1.hasNext() && it2.hasNext()) {
            props.add(Map.of(prop1, it1.next(), prop2, it2.next()));
        }
        

        return zipToMap(keys, props);
    }

}
