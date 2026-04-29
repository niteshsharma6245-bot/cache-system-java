package org.cache.core;

import org.cache.core.CacheEntry;
import org.cache.policy.EvictionPolicy ;
import java.util.HashMap ;
import java.util.Map ;

/**
 * Cache stores key-value pairs with limited capacity.
 * It uses EvictionPolicy to decide which key to remove.
 */

public class Cache< K , V > {
    private final int capacity;  // max items allowed
    private final Map<K, CacheEntry<V>> storage; // actual data
    private final EvictionPolicy<K> policy;  // decision maker

    public Cache(int capacity, EvictionPolicy<K> policy)
    {
        if (capacity <= 0)
        {
            throw new IllegalArgumentException("Capacity must be > 0");
        }
        this.capacity = capacity;
        this.storage = new HashMap<>();
        this.policy = policy;
    }

    public int size()
    {
        return storage.size();
    }

    /**
     * Retrieves value for a given key.
     * <p>
     * If key exists:
     * - Inform policy
     * - Return value
     * <p>
     * If key does NOT exist:
     * - Return null
     */
    public V get(K key) {
        // Step1: check if key exist
        if (!storage.containsKey(key)) {
            return null;
        }

        CacheEntry<V> entry = storage.get(key);

        // 🔥 TTL check
        if (entry.isExpired()) {
            storage.remove(key);
            return null;
        }

        // Step 2 : inform policy
        policy.keyAccessed(key);

        // Step 3 : return value
        return entry.value;
    }

    /**
     * Inserts or updates a key-value pair in cache.
     * <p>
     * If key exists:
     * - Update value
     * - Inform policy
     * <p>
     * If key is new:
     * - If cache is full → evict using policy
     * - Insert new key
     * - Inform policy
     */

    public void put(K key, V value, long ttlMillis)
    {
        if (storage.containsKey(key)) {
            storage.put(key, new CacheEntry<>(value, ttlMillis));
            policy.keyAccessed(key);
            return;
        }

        // 🔥 NEW STEP: remove expired keys
        storage.entrySet().removeIf(entry -> entry.getValue().isExpired());

        // Step 2: If cache is full → evict
        if (storage.size() >= capacity)
        {
            K evictKey = policy.evictKey();
            if (evictKey != null)
            {
                storage.remove(evictKey);
            }
        }

        // Step 3: Insert new key
        storage.put(key, new CacheEntry<>(value, ttlMillis));

        // Step 4: Inform policy
        policy.keyAccessed(key);
    }

}