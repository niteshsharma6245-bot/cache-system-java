package org.cache.policy;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class LFUEvictionPolicy<K> implements EvictionPolicy<K>
{
    private final Map<K, Integer> freqMap = new HashMap<>();
    private final Map<Integer, LinkedHashSet<K>> freqListMap = new HashMap<>();
    private int minFreq = 0;

    @Override
    public void keyAccessed(K key)
    {
        int freq = freqMap.getOrDefault(key, 0);

        // Remove from old frequency list
        if (freq > 0)
        {
            LinkedHashSet<K> set = freqListMap.get(freq);
            set.remove(key);
            if (set.isEmpty())
            {
                freqListMap.remove(freq);
                if (minFreq == freq) minFreq++;
            }
        }

        // Add to new frequency list
        int newFreq = freq + 1;
        freqMap.put(key, newFreq);

        freqListMap
                .computeIfAbsent(newFreq, k -> new LinkedHashSet<>())
                .add(key);

        if (minFreq == 0 || newFreq < minFreq)
        {
            minFreq = newFreq;
        }
    }

    @Override
    public K evictKey()
    {
        if (!freqListMap.containsKey(minFreq)) return null;

        LinkedHashSet<K> set = freqListMap.get(minFreq);
        K key = set.iterator().next();

        set.remove(key);
        if (set.isEmpty())
        {
            freqListMap.remove(minFreq);
        }

        freqMap.remove(key);
        return key;
    }
}