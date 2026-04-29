# Cache System in Java

## Overview

A modular cache system supporting multiple eviction strategies and time-based expiration (TTL).

## Features

* LRU (Least Recently Used)
* FIFO (First In First Out)
* LFU (Least Frequently Used)
* TTL (Time-To-Live) support
* Lazy and proactive cleanup of expired entries
* Strategy Design Pattern

## Usage

```java
Cache<Integer, String> cache =
    new Cache<>(2, new LRUEvictionPolicy<>());

cache.put(1, "A", 2000);
System.out.println(cache.get(1));
```

## Concepts Used

* Strategy Pattern
* HashMap, Set, Queue
* System Design Basics

## Future Improvements

* Thread-safe cache
* Background cleanup
* Distributed caching
