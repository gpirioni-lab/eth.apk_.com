package com.facebook.imagepipeline.memory;

/* compiled from: PoolBackend.kt */
public interface PoolBackend {
    Object get(int i);

    int getSize(Object obj);

    Object pop();

    void put(Object obj);
}
