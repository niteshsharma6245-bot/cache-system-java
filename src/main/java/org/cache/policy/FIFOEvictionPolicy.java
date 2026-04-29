package org.cache.policy;

import java.util.LinkedList;
import java.util.Queue;

public class FIFOEvictionPolicy<K> implements EvictionPolicy<K>
{
    private final Queue<K> queue = new LinkedList<>();

    @Override
    public void keyAccessed(K key)
    {
        // Only add if not already present
        if (!queue.contains(key))
        {
            queue.offer(key);
        }
    }

    @Override
    public K evictKey()
    {
        return queue.poll(); // removes oldest inserted
    }
}
