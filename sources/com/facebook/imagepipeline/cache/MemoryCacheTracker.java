package com.facebook.imagepipeline.cache;

/* compiled from: MemoryCacheTracker.kt */
public interface MemoryCacheTracker {
    void onCacheHit(Object obj);

    void onCacheMiss(Object obj);

    void onCachePut(Object obj);
}
