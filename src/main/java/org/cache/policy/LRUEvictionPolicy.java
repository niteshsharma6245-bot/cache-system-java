package org.cache.policy;

import java.util.LinkedHashSet;

public class LRUEvictionPolicy<K> implements EvictionPolicy<K>
{
    private final LinkedHashSet<K> set = new LinkedHashSet<>();

    @Override
    public void keyAccessed(K key)
    {
        set.remove(key);
        set.add(key);
    }

    @Override
    public K evictKey()
    {
        if (set.isEmpty()) return null;

        K oldest = set.iterator().next();
        set.remove(oldest);
        return oldest;
    }
}