package org.cache.core;

public class CacheEntry<V>
{
    public V value;
    public long expiryTime; // in milliseconds

    public CacheEntry(V value, long ttlMillis)
    {
        this.value = value;
        this.expiryTime = System.currentTimeMillis() + ttlMillis;
    }

    public boolean isExpired()
    {
        return System.currentTimeMillis() > expiryTime;
    }
}
