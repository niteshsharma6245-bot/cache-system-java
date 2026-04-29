package org.cache;

import org.cache.core.Cache;
import org.cache.policy.LRUEvictionPolicy;

public class Main
{
    public static void main(String[] args) throws InterruptedException
    {
        Cache<Integer, String> cache =
                new Cache<>(2, new LRUEvictionPolicy<>());

        cache.put(1, "A", 2000); // expires in 2 seconds

        System.out.println(cache.get(1)); // should print A

        Thread.sleep(3000); // wait 3 seconds

        System.out.println(cache.get(1)); // should print null (expired)
    }
}