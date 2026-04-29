package org.cache.policy;

/**
 * EvictionPolicy defines HOW a cache decides which key to remove.
 *
 * It does NOT store data.
 * It only tracks usage and makes decisions.
 *
 * K → represents the type of key (Integer, String, etc.)
 */
public interface EvictionPolicy<K>  // its a generic type
{
    /**
     * This method is called whenever a key is accessed.
     *
     * Access can be:
     * - get(key)
     * - put(key)
     *
     * Purpose:
     * To update internal tracking (like recency or frequency)
     */
    void keyAccessed(K key ) ;

    /**
     * This method is called when cache is full.
     *
     * Purpose:
     * To decide which key should be removed.
     *
     * Returns:
     * The key that should be evicted from cache
     */
    K evictKey() ;


}
