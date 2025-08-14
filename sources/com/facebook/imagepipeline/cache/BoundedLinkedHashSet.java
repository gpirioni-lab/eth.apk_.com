package com.facebook.imagepipeline.cache;

import java.util.LinkedHashSet;

/* compiled from: BoundedLinkedHashSet.kt */
public final class BoundedLinkedHashSet {
    private final LinkedHashSet linkedHashSet;
    private final int maxSize;

    public BoundedLinkedHashSet(int i) {
        this.maxSize = i;
        this.linkedHashSet = new LinkedHashSet(i);
    }

    public final synchronized boolean contains(Object obj) {
        return this.linkedHashSet.contains(obj);
    }

    public final synchronized boolean add(Object obj) {
        if (this.linkedHashSet.size() == this.maxSize) {
            LinkedHashSet linkedHashSet2 = this.linkedHashSet;
            linkedHashSet2.remove(linkedHashSet2.iterator().next());
        }
        this.linkedHashSet.remove(obj);
        return this.linkedHashSet.add(obj);
    }
}
